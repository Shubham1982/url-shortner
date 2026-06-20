package com.url.urlshortner.service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UrlShortenResponse {
    private String shortUrl;
    private String originalUrl;
    private LocalDateTime expiresAt;
}
