package com.marcos.password_validator.domain.rule;

public class MinLengthRule implements PasswordRules {
    @Override
    public String validate(String password) {
        if (password == null || password.length() < 8) {
            return "Password must have at least 8 characters.";
        }
        return null;
    }
}
