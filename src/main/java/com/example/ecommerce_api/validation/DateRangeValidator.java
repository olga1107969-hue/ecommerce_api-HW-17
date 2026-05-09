package com.example.ecommerce_api.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.lang.reflect.Field;
import java.time.LocalDate;

public class DateRangeValidator implements ConstraintValidator<ValidDateRange, Object> {
    @Override
    public boolean isValid(Object obj, ConstraintValidatorContext context) {
        try {
            Field startField = obj.getClass().getDeclaredField("startDate");
            Field endField = obj.getClass().getDeclaredField("endDate");
            startField.setAccessible(true);
            endField.setAccessible(true);

            LocalDate start = (LocalDate) startField.get(obj);
            LocalDate end = (LocalDate) endField.get(obj);

            if (start == null || end == null) return true;
            return start.isBefore(end);
        } catch (Exception e) {
            return false;
        }
    }
}
