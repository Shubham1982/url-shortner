package com.url.urlshortner.controller;

import com.url.urlshortner.security.AuthoritiesConstants;
import com.url.urlshortner.security.CustomUserDetails;
import com.url.urlshortner.service.UrlService;
import com.url.urlshortner.service.dto.UrlShortenRequest;
import com.url.urlshortner.service.dto.UrlShortenResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequiredArgsConstructor
public class UrlController {

    private final UrlService urlService;

    @PostMapping("/api/url/shorten")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ROLE_ADMIN + "\", \"" + AuthoritiesConstants.ROLE_USER + "\")")
    public ResponseEntity<UrlShortenResponse> shortenUrl(
            @RequestBody UrlShortenRequest request,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        
        UrlShortenResponse response = urlService.shortenUrl(request, userDetails.getId());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{shortCode:[a-zA-Z0-9]+}")
    public ResponseEntity<Void> resolveUrl(@PathVariable String shortCode) {
        String originalUrl = urlService.resolveUrl(shortCode);
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(originalUrl))
                .build();
    }
}
