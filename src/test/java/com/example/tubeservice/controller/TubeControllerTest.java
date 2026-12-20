package com.example.tubeservice.controller;

import com.example.tubeservice.dto.DownloadRequest;
import com.example.tubeservice.dto.DownloadResponse;
import com.example.tubeservice.dto.VersionResponse;
import com.example.tubeservice.service.TubeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import com.example.tubeservice.config.SecurityConfig;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TubeController.class)
@Import(SecurityConfig.class)
class TubeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TubeService tubeService;

    @Test
    @WithMockUser
    void healthCheckShouldReturn200() throws Exception {
        mockMvc.perform(head("/tube/health-check"))
               .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(authorities = "SCOPE_read")
    void getVersionShouldReturnVersion() throws Exception {
        when(tubeService.getVersion()).thenReturn(new VersionResponse("1.0.0"));

        mockMvc.perform(get("/tube/version"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.version").value("1.0.0"));
    }

    @Test
    @WithMockUser(authorities = "SCOPE_write")
    void downloadVideoShouldReturnSuccess() throws Exception {
        when(tubeService.downloadVideo(any())).thenReturn(
            new DownloadResponse("Download started successfully."));

        mockMvc.perform(post("/tube/url")
               .contentType(MediaType.APPLICATION_JSON)
               .content("{\"url\":\"https://www.youtube.com/watch?v=dQw4w9WgXcQ\"}"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.message").value("Download started successfully."));
    }
}