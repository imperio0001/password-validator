package com.marcos.password_validator.infrastructure.controller;


import com.marcos.password_validator.application.dto.PasswordRequest;
import com.marcos.password_validator.application.dto.PasswordResponse;
import com.marcos.password_validator.application.usecase.ValidatePasswordUseCase;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/password")
public class PasswordController {

    private final ValidatePasswordUseCase useCase;

    public PasswordController(ValidatePasswordUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping("/validate")
    public PasswordResponse validate(@RequestBody PasswordRequest request) {
        var errors = useCase.execute(request.password);
        return new PasswordResponse(errors);
    }
}
