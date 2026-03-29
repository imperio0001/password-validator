package com.marcos.password_validator.domain.validator;

import com.marcos.password_validator.domain.rule.PasswordRules;

import java.util.List;
import java.util.stream.Collectors;

public class PasswordValidator {

    private final List<PasswordRules> rules;

    public PasswordValidator(List<PasswordRules> rules) {
        this.rules = rules;
    }

    public List<String> validate(String password) {
        return rules.stream()
                .map(rule -> rule.validate(password))
                .filter(error -> error != null)
                .collect(Collectors.toList());
    }
}
