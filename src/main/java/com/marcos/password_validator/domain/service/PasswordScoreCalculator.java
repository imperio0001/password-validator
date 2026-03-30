package com.marcos.password_validator.domain.service;

import java.time.LocalDateTime;

public class PasswordScoreCalculator {

    public int calculate(String password) {
        int score = 0;

        if (password.length() >= 8) score += 20;
        if(password.matches(".*[A-Z].*")) score += 20;
        if(password.matches(".*[0-9].*")) score += 20;
        if(password.matches(".*[!@#$%^&*()].*")) score += 20;
        if(!password.contains(" ")) score += 20;
        return score;
    }
}
