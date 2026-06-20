package com.url.urlshortner.service.impl;

import com.url.urlshortner.domain.Role;
import com.url.urlshortner.repository.RoleRepository;
import com.url.urlshortner.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Override
    @Transactional
    public Role addRole(String name) {
        if (roleRepository.findByName(name).isPresent()) {
            throw new RuntimeException("Role already exists!");
        }
        return roleRepository.save(Role.builder().name(name).build());
    }
}
