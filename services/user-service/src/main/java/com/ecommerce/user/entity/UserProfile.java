package com.ecommerce.user.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
@Entity @Table(name="user_profiles") @Data @Builder @NoArgsConstructor @AllArgsConstructor
public class UserProfile {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(unique=true) private String username;
    @Column(unique=true) private String email;
    private String firstName, lastName, phone, address, city, country;
    @Column(updatable=false) private LocalDateTime createdAt;
    @PrePersist protected void onCreate(){ createdAt=LocalDateTime.now(); }
}
