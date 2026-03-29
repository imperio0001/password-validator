package com.marcos.password_validator.infrastructure.config;

import com.marcos.password_validator.application.usecase.ValidatePasswordUseCase;
import com.marcos.password_validator.domain.rule.*;
import com.marcos.password_validator.domain.validator.PasswordValidator;
import org.springframework.context.annotation.*;

import java.util.List;

@Configuration
public class AppConfig {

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
    public ValidatePasswordUseCase validatePasswordUseCase(PasswordValidator validator) {
        return new ValidatePasswordUseCase(validator);
    }
}
