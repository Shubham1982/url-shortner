package com.url.urlshortner.service;

import com.url.urlshortner.service.dto.UrlShortenRequest;
import com.url.urlshortner.service.dto.UrlShortenResponse;

public interface UrlService {
    UrlShortenResponse shortenUrl(UrlShortenRequest request, Long userId);
    String resolveUrl(String shortCode);
}
