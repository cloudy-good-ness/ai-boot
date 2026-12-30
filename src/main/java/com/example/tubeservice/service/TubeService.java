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

    @Value("${application.release}")
    private String release;

    @Value("${application.semver}")
    private String semver;

    public VersionResponse getVersion() {
        return new VersionResponse(release, semver);
    }

    public DownloadResponse downloadVideo(DownloadRequest request) {
        // Here you would implement the actual YouTube download logic
        // This is just a placeholder implementation
        return new DownloadResponse("Download started successfully.");
    }
}