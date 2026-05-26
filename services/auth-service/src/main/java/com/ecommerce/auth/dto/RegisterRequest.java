package com.ecommerce.auth.dto;
import jakarta.validation.constraints.*;
import lombok.Data;
@Data public class RegisterRequest {
    @NotBlank @Size(min=3,max=20) private String username;
    @Email @NotBlank private String email;
    @NotBlank @Size(min=6) private String password;
}
