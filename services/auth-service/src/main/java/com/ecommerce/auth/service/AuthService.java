package com.ecommerce.auth.service;
import com.ecommerce.auth.dto.*;
import com.ecommerce.auth.entity.*;
import com.ecommerce.auth.repository.UserRepository;
import com.ecommerce.auth.security.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service @RequiredArgsConstructor @Slf4j
public class AuthService {
    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtService jwt;
    private final AuthenticationManager authManager;
    public AuthResponse register(RegisterRequest r){
        if(repo.existsByUsername(r.getUsername())) throw new RuntimeException("Username already taken");
        if(repo.existsByEmail(r.getEmail())) throw new RuntimeException("Email already registered");
        User u=User.builder().username(r.getUsername()).email(r.getEmail()).password(encoder.encode(r.getPassword())).role(Role.USER).enabled(true).build();
        repo.save(u); log.info("Registered: {}", u.getUsername());
        return buildResponse(u);
    }
    public AuthResponse login(LoginRequest r){
        authManager.authenticate(new UsernamePasswordAuthenticationToken(r.getUsername(),r.getPassword()));
        User u=repo.findByUsername(r.getUsername()).orElseThrow();
        return buildResponse(u);
    }
    public AuthResponse refreshToken(String token){
        String username=jwt.extractUsername(token);
        User u=repo.findByUsername(username).orElseThrow();
        if(!jwt.isTokenValid(token,u)) throw new RuntimeException("Invalid refresh token");
        return AuthResponse.builder().accessToken(jwt.generateToken(u)).refreshToken(token)
            .tokenType("Bearer").expiresIn(jwt.getExpirationTime()).username(u.getUsername()).email(u.getEmail()).role(u.getRole().name()).build();
    }
    private AuthResponse buildResponse(User u){
        return AuthResponse.builder().accessToken(jwt.generateToken(u)).refreshToken(jwt.generateRefreshToken(u))
            .tokenType("Bearer").expiresIn(jwt.getExpirationTime()).username(u.getUsername()).email(u.getEmail()).role(u.getRole().name()).build();
    }
}
