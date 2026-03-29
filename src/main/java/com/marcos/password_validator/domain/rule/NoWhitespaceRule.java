package com.marcos.password_validator.domain.rule;

public class NoWhitespaceRule implements PasswordRules {

    @Override
    public String validate(String password) {
        if (password.contains(" ")) {
            return "Password not must contain white spaces.";
        }
        return null;
    }
}
