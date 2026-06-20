package com.url.urlshortner.controller;

import com.url.urlshortner.domain.Role;
import com.url.urlshortner.security.AuthoritiesConstants;
import com.url.urlshortner.service.RoleService;
import com.url.urlshortner.service.dto.RoleRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    @PostMapping
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ROLE_ADMIN + "\")")
    public ResponseEntity<Role> addRole(@RequestBody RoleRequest request) {
        return ResponseEntity.ok(roleService.addRole(request.getName()));
    }
}
