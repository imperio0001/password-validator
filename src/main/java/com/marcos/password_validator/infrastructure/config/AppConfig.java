package com.marcos.password_validator.infrastructure.config;

import com.marcos.password_validator.application.usecase.ValidatePasswordUseCase;
import com.marcos.password_validator.domain.repository.InMemoryPasswordValidationRepository;
import com.marcos.password_validator.domain.repository.PasswordValidationRepository;
import com.marcos.password_validator.domain.rule.*;
import com.marcos.password_validator.domain.service.PasswordScoreCalculator;
import com.marcos.password_validator.domain.validator.PasswordValidator;
import org.springframework.context.annotation.*;

import java.util.List;

@Configuration
public class AppConfig {

    @Bean
    public PasswordScoreCalculator passwordScoreCalculator() {
        return new PasswordScoreCalculator();
    }

    @Bean
    public PasswordValidationRepository passwordValidationRepository() {
        return new InMemoryPasswordValidationRepository();
    }

    @Bean
    public PasswordValidator passwordValidator() {
        return new PasswordValidator(List.of(
                new MinLengthRule(),
                new UppercaseRule(),
                new NumberRule(),
                new SpecialCharacterRule(),
                new NoWhitespaceRule()
        ));
    }

    @Bean
    public ValidatePasswordUseCase validatePasswordUseCase(
            PasswordValidator validator,
            PasswordScoreCalculator calculator,
            PasswordValidationRepository repository
    ) {
        return new ValidatePasswordUseCase(validator, calculator, repository);
    }
}
