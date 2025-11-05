package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "users")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(unique = true, nullable = false)
    @NotBlank
    private String username; // 학번 혹은 배포된 계정 ID


    @NotBlank
    private String password; // BCrypt


    @Enumerated(EnumType.STRING)
    private Role role = Role.STUDENT;


    private String displayName; // 기명일 때 노출


    private boolean enabled = true;
}