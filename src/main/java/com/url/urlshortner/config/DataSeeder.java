package com.url.urlshortner.config;

import com.url.urlshortner.domain.Role;
import com.url.urlshortner.domain.User;
import com.url.urlshortner.repository.RoleRepository;
import com.url.urlshortner.security.AuthoritiesConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final com.url.urlshortner.repository.UserRepository userRepository;
    private final org.springframework.security.crypto.password.PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if (roleRepository.findByName(AuthoritiesConstants.ROLE_ADMIN).isEmpty()) {
            roleRepository.save(Role.builder().name(AuthoritiesConstants.ROLE_ADMIN).build());
        }
        if (roleRepository.findByName(AuthoritiesConstants.ROLE_USER).isEmpty()) {
            roleRepository.save(Role.builder().name(AuthoritiesConstants.ROLE_USER).build());
        }

        if (userRepository.findByUsername("admin").isEmpty()) {
            Role adminRole = roleRepository.findByName(AuthoritiesConstants.ROLE_ADMIN).get();
            User admin = User.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("admin"))
                    .roles(java.util.Set.of(adminRole))
                    .build();
            userRepository.save(admin);
        }
    }
}
