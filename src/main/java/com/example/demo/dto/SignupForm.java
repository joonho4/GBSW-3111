package com.example.demo.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class SignupForm {

    @NotBlank @Size(min=3, max=50)
    private String username;

    @NotBlank @Size(min=6, max=100)
    private String password;

    @NotBlank @Size(min=6, max=100)
    private String confirmPassword;

    @Size(max=100)
    private String displayName;
}
