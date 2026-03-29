package com.marcos.password_validator.application.usecase;

import com.marcos.password_validator.domain.validator.PasswordValidator;
import java.util.List;

public class ValidatePasswordUseCase {

    private final PasswordValidator validator;

    public ValidatePasswordUseCase(PasswordValidator validator) {
        this.validator = validator;
    }

    public List<String> execute(String password) {
        return validator.validate(password);
    }
}