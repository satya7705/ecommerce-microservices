package com.ecommerce.auth.config;
import com.ecommerce.auth.dto.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
@RestControllerAdvice @Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidation(MethodArgumentNotValidException e){
        return ResponseEntity.badRequest().body(ApiResponse.error(e.getBindingResult().getFieldError().getDefaultMessage()));
    }
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ApiResponse<Void>> handleBadCreds(){ return ResponseEntity.status(401).body(ApiResponse.error("Invalid credentials")); }
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse<Void>> handleRuntime(RuntimeException e){ log.error(e.getMessage()); return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage())); }
}
