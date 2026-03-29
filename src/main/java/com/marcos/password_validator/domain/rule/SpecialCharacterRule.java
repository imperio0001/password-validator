package com.marcos.password_validator.domain.rule;

public class SpecialCharacterRule implements PasswordRules {

    @Override
    public String validate(String password) {
        if (!password.matches(".*[!@#$%^&*()].*")) {
            return "Password must contain at least one special character.";
        }
        return null;
    }
}
