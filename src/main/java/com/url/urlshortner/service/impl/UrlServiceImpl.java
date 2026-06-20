package com.url.urlshortner.service.impl;

import com.url.urlshortner.domain.UrlMapping;
import com.url.urlshortner.domain.User;
import com.url.urlshortner.repository.UrlMappingRepository;
import com.url.urlshortner.repository.UserRepository;
import com.url.urlshortner.service.UrlService;
import com.url.urlshortner.service.dto.UrlShortenRequest;
import com.url.urlshortner.service.dto.UrlShortenResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UrlServiceImpl implements UrlService {

    private final UrlMappingRepository urlMappingRepository;
    private final UserRepository userRepository;
    @Override
    @Transactional
    public UrlShortenResponse shortenUrl(UrlShortenRequest request, Long userId) {
        String originalUrl = request.getOriginalUrl();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String shortCode = generateShortCode();

        UrlMapping mapping = UrlMapping.builder()
                .originalUrl(originalUrl)
                .shortCode(shortCode)
                .createdAt(LocalDateTime.now())
                .expiresAt(LocalDateTime.now().plusDays(30))
                .user(user)
                .build();

        urlMappingRepository.save(mapping);

        return UrlShortenResponse.builder()
                .shortUrl(shortCode)
                .originalUrl(originalUrl)
                .expiresAt(mapping.getExpiresAt())
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public String resolveUrl(String shortCode) {
        UrlMapping mapping = urlMappingRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new RuntimeException("URL not found"));

        if (mapping.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("URL expired");
        }

        return mapping.getOriginalUrl();
    }

    private String generateShortCode() {
        return UUID.randomUUID().toString().substring(0, 8);
    }
}
