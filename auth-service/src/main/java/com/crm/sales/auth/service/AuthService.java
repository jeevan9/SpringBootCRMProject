package com.crm.sales.auth.service;

import com.crm.sales.auth.dto.AuthRequest;
import com.crm.sales.auth.dto.AuthResponse;
import com.crm.sales.auth.entity.Role;
import com.crm.sales.auth.entity.User;
import com.crm.sales.auth.repository.UserRepository;
import com.crm.sales.auth.util.JwtUtils;
import com.crm.sales.common.exception.BusinessException;
import com.crm.sales.common.security.JwtUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    public AuthResponse authenticate(AuthRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BusinessException("ERR_AUTH_001", "Invalid Credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BusinessException("ERR_AUTH_001", "Invalid Credentials");
        }

        if (user.getEnabled() == 'N') {
            throw new BusinessException("ERR_AUTH_002", "User account is disabled");
        }

        List<String> roles = user.getRoles().stream()
                .map(Role::getName)
                .collect(Collectors.toList());

        JwtUser jwtUser = JwtUser.builder()
                .userId(user.getId())
                .username(user.getUsername())
                .resourceId(user.getResourceId())
                .roles(roles)
                .build();

        String token = jwtUtils.generateToken(jwtUser);
        return new AuthResponse(token, user.getUsername(), user.getResourceId());
    }
}
