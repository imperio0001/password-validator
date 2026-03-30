package com.marcos.password_validator.application.usecase;

import com.marcos.password_validator.domain.model.PasswordValidation;
import com.marcos.password_validator.domain.repository.PasswordValidationRepository;
import com.marcos.password_validator.domain.service.PasswordScoreCalculator;
import com.marcos.password_validator.domain.validator.PasswordValidator;
import java.util.List;

import java.util.List;

public class ValidatePasswordUseCase {

    private final PasswordValidator validator;
    private final PasswordScoreCalculator scoreCalculator;
    private final PasswordValidationRepository repository;

    public ValidatePasswordUseCase(
            PasswordValidator validator,
            PasswordScoreCalculator scoreCalculator,
            PasswordValidationRepository repository
    ) {
        this.validator = validator;
        this.scoreCalculator = scoreCalculator;
        this.repository = repository;
    }

    public Result execute(String password) {
        List<String> errors = validator.validate(password);
        int score = scoreCalculator.calculate(password);

        repository.save(new PasswordValidation(password, score));

        return new Result(errors.isEmpty(), score, errors);
    }

    public static class Result {
        public boolean valid;
        public int score;
        public List<String> errors;

        public Result(boolean valid, int score, List<String> errors) {
            this.valid = valid;
            this.score = score;
            this.errors = errors;
        }
    }
}