package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter @Setter
public class Letter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank
    private String title;


    @Lob
    @NotBlank
    private String content;


    // 익명/기명 선택
    private boolean anonymous = true;


    // 작성자(선택)
    private String authorName; // anonymous=false일 때 저장


    @ManyToOne(fetch = FetchType.LAZY)
    private UserAccount createdBy;


    @Enumerated(EnumType.STRING)
    private Status status = Status.SUBMITTED;


    private LocalDateTime createdAt = LocalDateTime.now();


    public enum Status {SUBMITTED, IN_PROGRESS, RESOLVED, REJECTED}
}