package com.example.tubeservice.controller;

import com.example.tubeservice.config.SecurityConfig;
import com.example.tubeservice.dto.DownloadRequest;
import com.example.tubeservice.dto.DownloadResponse;
import com.example.tubeservice.dto.VersionResponse;
import com.example.tubeservice.service.TubeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TubeController.class)
@Import(SecurityConfig.class)
class TubeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TubeService tubeService;

    @Test
    void healthCheckShouldReturn200() throws Exception {
        mockMvc.perform(head("/tube/health-check"))
               .andExpect(status().isOk());
    }

    @Test
    void healthCheckShouldAnswerGetForKubernetesProbes() throws Exception {
        mockMvc.perform(get("/tube/health-check"))
               .andExpect(status().isOk());
    }

    @Test
    void getVersionShouldReturnReleaseAndSemverToAnySignedInUser() throws Exception {
        when(tubeService.getVersion()).thenReturn(new VersionResponse("Release 42", "0.1.7"));

        mockMvc.perform(get("/tube/version")
               .with(jwt().authorities(new SimpleGrantedAuthority("SCOPE_profile"))))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.release").value("Release 42"))
               .andExpect(jsonPath("$.semver").value("0.1.7"));
    }

    @Test
    void getVersionShouldRejectAnonymousCallers() throws Exception {
        mockMvc.perform(get("/tube/version"))
               .andExpect(status().isUnauthorized());
    }

    @Test
    void downloadVideoShouldRejectTokensWithoutWriteScope() throws Exception {
        mockMvc.perform(post("/tube/url")
               .with(jwt().authorities(new SimpleGrantedAuthority("SCOPE_profile")))
               .contentType(MediaType.APPLICATION_JSON)
               .content("{\"url\":\"https://www.youtube.com/watch?v=dQw4w9WgXcQ\"}"))
               .andExpect(status().isForbidden());
    }

    @Test
    void downloadVideoShouldReturnSuccess() throws Exception {
        when(tubeService.downloadVideo(any())).thenReturn(
            new DownloadResponse("Download started successfully."));

        mockMvc.perform(post("/tube/url")
               .with(jwt().authorities(new SimpleGrantedAuthority("SCOPE_write")))
               .contentType(MediaType.APPLICATION_JSON)
               .content("{\"url\":\"https://www.youtube.com/watch?v=dQw4w9WgXcQ\"}"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.message").value("Download started successfully."));
    }
}
