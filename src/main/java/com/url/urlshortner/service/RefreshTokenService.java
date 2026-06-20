package com.url.urlshortner.service;

import com.url.urlshortner.domain.RefreshToken;
import java.util.Optional;

public interface RefreshTokenService {
    RefreshToken createRefreshToken(Long userId);
    RefreshToken verifyExpiration(RefreshToken token);
    Optional<RefreshToken> findByToken(String token);
    int deleteByUserId(Long userId);
}
