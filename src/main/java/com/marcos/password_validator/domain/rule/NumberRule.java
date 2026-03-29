package com.marcos.password_validator.domain.rule;

public class NumberRule implements PasswordRules {
    @Override
    public String validate(String password) {
        if (!password.matches(".*[0-9].*")) {
            return "Password must contain at least one number.";
        }
        return null;
    }
}
