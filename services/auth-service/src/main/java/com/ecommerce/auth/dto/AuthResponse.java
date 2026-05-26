package com.ecommerce.auth.dto;
import lombok.*;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class AuthResponse {
    private String accessToken, refreshToken, tokenType, username, email, role;
    private Long expiresIn;
}
