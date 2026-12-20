package com.example.tubeservice.service;

import com.example.tubeservice.dto.DownloadRequest;
import com.example.tubeservice.dto.DownloadResponse;
import com.example.tubeservice.dto.VersionResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TubeService {

    @Value("${application.version}")
    private String version;

    public VersionResponse getVersion() {
        return new VersionResponse(version);
    }

    public DownloadResponse downloadVideo(DownloadRequest request) {
        // Here you would implement the actual YouTube download logic
        // This is just a placeholder implementation
        return new DownloadResponse("Download started successfully.");
    }
}