package com.example.identity_service.util;

import jakarta.validation.ConstraintValidator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public class EnumPatternValidator implements ConstraintValidator<EnumPattern, Enum> {
    private Pattern pattern;

    @Override
    public void initialize(EnumPattern enumPattern) {
        try {
            pattern = Pattern.compile(enumPattern.regexp());
        } catch (PatternSyntaxException e) {
            throw new IllegalArgumentException("Given regex invalid", e);
        }
    }

    @Override
    public boolean isValid(Enum value, jakarta.validation.ConstraintValidatorContext context) {
        if (value == null) {
            return true; // Consider null as valid, use @NotNull for null checks
        }
        Matcher m = pattern.matcher(value.name());
        return m.matches();
    }
}
