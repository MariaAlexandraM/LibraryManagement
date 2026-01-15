package com.example.project.validators;

import com.example.project.constants.Role;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = RoleSubsetValidator.class)
public @interface RoleSubset {
    Role[] anyOf();
    String message() default "must be any of {anyOf}";
    Class<?>[] groups() default {}; // nu le folosim
    Class<? extends Payload>[] payload() default {};
}
