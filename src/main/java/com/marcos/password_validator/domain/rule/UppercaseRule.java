package com.marcos.password_validator.domain.rule;

public class UppercaseRule implements PasswordRules {
    @Override
    public String validate(String password) {
        if (!password.matches(".*[A-Z].*")){
            return "Password must contain at least one uppercase letter";
        }
        return null;
    }
}
