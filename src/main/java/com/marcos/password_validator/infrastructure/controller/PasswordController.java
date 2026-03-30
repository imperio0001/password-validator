package com.marcos.password_validator.infrastructure.controller;


import com.marcos.password_validator.application.dto.PasswordRequest;
import com.marcos.password_validator.application.dto.PasswordResponse;
import com.marcos.password_validator.application.usecase.ValidatePasswordUseCase;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/password")
public class PasswordController {

    private final ValidatePasswordUseCase useCase;

    public PasswordController(ValidatePasswordUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping("/validate")
    public Object validate(@RequestBody PasswordRequest request) {
        return useCase.execute(request.password);
    }

/*    @GetMapping("/history")
    public List<?> history() {
        return repository.findAll();
    }*/
}
