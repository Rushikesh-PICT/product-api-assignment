package com.rushikesh.productapi.service;

import com.rushikesh.productapi.controller.dto.req.LoginRequest;
import com.rushikesh.productapi.controller.dto.res.AuthResponse;
import com.rushikesh.productapi.entity.user.RefreshToken;
import com.rushikesh.productapi.entity.user.User;
import com.rushikesh.productapi.repository.RefreshTokenRepository;
import com.rushikesh.productapi.repository.RoleRepository;
import com.rushikesh.productapi.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepo;
    private final RefreshTokenRepository refreshRepo;
    private final JwtService jwtService;
    private final AuthenticationManager authManager;

    public AuthResponse login(LoginRequest request) {

        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        User user = userRepo.findByUsername(request.getUsername()).orElseThrow();

        String accessToken = jwtService.generateToken(
                new org.springframework.security.core.userdetails.User(
                        user.getUsername(),
                        user.getPassword(),
                        user.getRoles().stream()
                                .map(r -> new SimpleGrantedAuthority(r.getName().name()))
                                .toList()
                )
        );

        String refreshToken = UUID.randomUUID().toString();

        RefreshToken token = new RefreshToken();
        token.setToken(refreshToken);
        token.setUsername(user.getUsername());
        token.setExpiryDate(LocalDateTime.now().plusDays(7));
        refreshRepo.save(token);

        return new AuthResponse(accessToken, refreshToken);
    }

    @Transactional
    public AuthResponse refresh(String oldToken) {

        RefreshToken stored = refreshRepo.findByToken(oldToken)
                .orElseThrow();

        if (stored.isRevoked() || stored.getExpiryDate().isBefore(LocalDateTime.now()))
            throw new RuntimeException("Invalid refresh token");

        stored.setRevoked(true);

        User user = userRepo.findByUsername(stored.getUsername()).orElseThrow();

        String newAccess = jwtService.generateToken(
                new org.springframework.security.core.userdetails.User(
                        user.getUsername(),
                        user.getPassword(),
                        user.getRoles().stream()
                                .map(r -> new SimpleGrantedAuthority(r.getName().name()))
                                .toList()
                )
        );

        String newRefresh = UUID.randomUUID().toString();

        RefreshToken newToken = new RefreshToken();
        newToken.setToken(newRefresh);
        newToken.setUsername(user.getUsername());
        newToken.setExpiryDate(LocalDateTime.now().plusDays(7));

        refreshRepo.save(newToken);

        return new AuthResponse(newAccess, newRefresh);
    }
}
