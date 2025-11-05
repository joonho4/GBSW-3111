package com.example.demo.entity;

public enum Role {
    STUDENT, ADMIN;

    public String getRole() {
        return "ROLE_" + this.name();
    }
}