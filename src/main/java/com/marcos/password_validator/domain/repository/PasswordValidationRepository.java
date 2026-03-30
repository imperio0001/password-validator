package com.marcos.password_validator.domain.repository;

import com.marcos.password_validator.domain.model.PasswordValidation;
import java.util.List;

public interface PasswordValidationRepository {

    void save(PasswordValidation validation);

    List<PasswordValidation> findAll();
}
