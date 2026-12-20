package com.example.tubeservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class DownloadRequest {
    @NotBlank(message = "URL cannot be empty")
    @Pattern(
        regexp = "^https?://(?:www\\.)?youtube\\.com/watch\\?v=[\\w-]+$",
        message = "Invalid YouTube URL format"
    )
    private String url;
}