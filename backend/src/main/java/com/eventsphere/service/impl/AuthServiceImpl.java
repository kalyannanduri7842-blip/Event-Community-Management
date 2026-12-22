package com.eventsphere.service.impl;

import com.eventsphere.dto.EventSphereDtos.*;
import com.eventsphere.entity.CoreIdentityEventEntities.*;
import com.eventsphere.enums.RoleType;
import com.eventsphere.exception.EventSphereExceptions.*;
import com.eventsphere.repository.EventSphereRepositories.*;
import com.eventsphere.security.JwtTokenProvider;
import com.eventsphere.service.AuthService;
import com.eventsphere.util.AuditHelper;
import com.eventsphere.validation.RateLimiterService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {
    private final AuthenticationManager authManager;
    private final UserRepo userRepo;
    private final RoleRepo roleRepo;
    private final UserProfileRepo profileRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final RateLimiterService rateLimiter;
    private final AuditHelper auditHelper;

    private AuthUserDto toDto(UserEntity u) {
        UserProfileEntity p = profileRepo.findByUserId(u.getId()).orElse(null);
        return new AuthUserDto(u.getId(), u.getFullName(), u.getEmail(),
            u.getRoles().stream().map(r -> r.getName().name()).sorted().toList(),
            u.getActive(), u.getEmailVerified(),
            p != null ? p.getOrganizationName() : null, p != null ? p.getCity() : null);
    }

    @Override
    public AuthResponse login(LoginRequest req, String clientIp) {
        rateLimiter.check("LOGIN:" + clientIp);
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.email(), req.password()));
        UserEntity u = userRepo.findByEmail(req.email()).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        List<String> roles = u.getRoles().stream().map(r -> r.getName().name()).sorted().toList();
        auditHelper.record("LOGIN", "USER", u.getId().toString(), "Roles=" + roles);
        return new AuthResponse(jwtTokenProvider.generateToken(u.getEmail(), roles), toDto(u));
    }

    @Override
    public AuthResponse register(RegisterRequest req, String clientIp) {
        rateLimiter.check("REG:" + clientIp);
        if (userRepo.existsByEmail(req.email())) {
            throw new ConflictException("Email already registered: " + req.email());
        }
        RoleType rt = req.role() != null && req.role() != RoleType.SUPER_ADMIN ? req.role() : RoleType.STUDENT_MEMBER;
        RoleEntity role = roleRepo.findByName(rt).orElseThrow(() -> new ResourceNotFoundException("Role not found"));
        UserEntity u = userRepo.save(UserEntity.builder()
            .fullName(req.fullName()).email(req.email())
            .passwordHash(passwordEncoder.encode(req.password()))
            .active(true).emailVerified(true).roles(Set.of(role)).build());
        profileRepo.save(UserProfileEntity.builder().user(u).organizationName(req.organizationName()).city(req.city()).build());
        auditHelper.record("REGISTER", "USER", u.getId().toString(), rt.name());
        return new AuthResponse(jwtTokenProvider.generateToken(u.getEmail(), List.of(rt.name())), toDto(u));
    }

    @Override
    @Transactional(readOnly = true)
    public AuthUserDto currentProfile() {
        return toDto(userRepo.findByEmail(auditHelper.currentUsername()).orElseThrow(() -> new ResourceNotFoundException("User not found")));
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuthUserDto> listUsers() {
        return userRepo.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public AuthUserDto toggleUserActive(Long id, boolean active) {
        UserEntity u = userRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        u.setActive(active);
        UserEntity saved = userRepo.save(u);
        auditHelper.record("USER_ACTIVE_TOGGLE", "USER", id.toString(), "active=" + active);
        return toDto(saved);
    }
}
