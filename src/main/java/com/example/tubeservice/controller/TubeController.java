package com.example.tubeservice.controller;

import com.example.tubeservice.dto.DownloadRequest;
import com.example.tubeservice.dto.DownloadResponse;
import com.example.tubeservice.dto.VersionResponse;
import com.example.tubeservice.service.TubeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tube")
@RequiredArgsConstructor
public class TubeController {

    private final TubeService tubeService;

    // Kubernetes HTTP probes use GET; HEAD is kept for existing callers
    @RequestMapping(value = "/health-check", method = {RequestMethod.GET, RequestMethod.HEAD})
    public ResponseEntity<Void> healthCheck() {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/version")
    public ResponseEntity<VersionResponse> getVersion() {
        return ResponseEntity.ok(tubeService.getVersion());
    }

    @PostMapping("/url")
    public ResponseEntity<DownloadResponse> downloadVideo(
            @Valid @RequestBody DownloadRequest request) {
        return ResponseEntity.ok(tubeService.downloadVideo(request));
    }
}