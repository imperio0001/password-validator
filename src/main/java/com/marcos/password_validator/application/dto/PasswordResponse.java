package com.marcos.password_validator.application.dto;

import java.util.List;

public class PasswordResponse {
    public boolean valid;
    public List<String> errors;

    public PasswordResponse(List<String> errors) {
        this.valid = errors.isEmpty();
        this.errors = errors;
    }
}
