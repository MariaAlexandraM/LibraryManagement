package com.example.project.validators;

import com.example.project.constants.Role;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;

public class RoleSubsetValidator implements ConstraintValidator<RoleSubset, Role> {

    Role[] subset;

    @Override
    public void initialize(RoleSubset constraintAnnotation) {
        this.subset = constraintAnnotation.anyOf();
        //ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(Role role, ConstraintValidatorContext constraintValidatorContext) {
        return Arrays.asList(subset).contains(role);
    }
}
