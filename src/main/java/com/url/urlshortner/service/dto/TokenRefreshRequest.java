package com.url.urlshortner.service.dto;

import lombok.Data;

@Data
public class TokenRefreshRequest {
    private String refreshToken;
}
