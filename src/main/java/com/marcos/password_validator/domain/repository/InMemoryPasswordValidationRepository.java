package com.marcos.password_validator.domain.repository;

import com.marcos.password_validator.domain.model.PasswordValidation;

import java.util.ArrayList;
import java.util.List;

public class InMemoryPasswordValidationRepository implements PasswordValidationRepository {

    private final List<PasswordValidation> database = new ArrayList<>();

    @Override
    public void save(PasswordValidation validation) {
        database.add(validation);
    }

    @Override
    public List<PasswordValidation> findAll() {
        return database;
    }
}
