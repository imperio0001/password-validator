package com.marcos.password_validator.domain.model;

import java.time.LocalDateTime;

public class PasswordValidation {

    private String password;
    private int score;
    private LocalDateTime createdAt;

    public PasswordValidation(String password, int score) {
        this.password = password;
        this.score = score;
        this.createdAt = LocalDateTime.now();
    }

    public int getScore() {
        return score;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
