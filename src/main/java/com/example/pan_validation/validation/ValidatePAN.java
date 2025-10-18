package com.example.pan_validation.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PANValidator.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidatePAN {
    String message() default "Invalid PAN format";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
