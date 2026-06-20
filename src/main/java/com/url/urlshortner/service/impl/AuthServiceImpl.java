package com.url.urlshortner.service.impl;

import com.url.urlshortner.domain.RefreshToken;
import com.url.urlshortner.domain.Role;
import com.url.urlshortner.domain.User;
import com.url.urlshortner.repository.RoleRepository;
import com.url.urlshortner.repository.UserRepository;
import com.url.urlshortner.security.AuthoritiesConstants;
import com.url.urlshortner.security.CustomUserDetails;
import com.url.urlshortner.security.JwtTokenProvider;
import com.url.urlshortner.service.AuthService;
import com.url.urlshortner.service.RefreshTokenService;
import com.url.urlshortner.service.dto.AuthRequest;
import com.url.urlshortner.service.dto.AuthResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;
    private final RefreshTokenService refreshTokenService;

    @Override
    @Transactional
    public AuthResponse login(AuthRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        String jwt = tokenProvider.generateTokenFromUsername(userDetails.getUsername());
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(userDetails.getId());

        return new AuthResponse(jwt, refreshToken.getToken());
    }

    @Override
    @Transactional
    public void register(AuthRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username is already taken!");
        }

        Role role = roleRepository.findByName(AuthoritiesConstants.ROLE_USER)
                .orElseThrow(() -> new RuntimeException("Role not found: " + AuthoritiesConstants.ROLE_USER));

        Set<Role> roles = new HashSet<>();
        roles.add(role);

        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .roles(roles)
                .build();

        userRepository.save(user);
    }
}
