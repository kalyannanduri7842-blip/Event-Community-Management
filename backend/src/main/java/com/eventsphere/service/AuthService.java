package com.eventsphere.service;

import com.eventsphere.dto.EventSphereDtos.*;
import java.util.List;

public interface AuthService {
    AuthResponse login(LoginRequest request, String clientIp);
    AuthResponse register(RegisterRequest request, String clientIp);
    AuthUserDto currentProfile();
    List<AuthUserDto> listUsers();
    AuthUserDto toggleUserActive(Long id, boolean active);
}
