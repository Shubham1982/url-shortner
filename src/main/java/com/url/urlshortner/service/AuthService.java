package com.url.urlshortner.service;

import com.url.urlshortner.service.dto.AuthRequest;
import com.url.urlshortner.service.dto.AuthResponse;

public interface AuthService {
    AuthResponse login(AuthRequest request);
    void register(AuthRequest request);
}
