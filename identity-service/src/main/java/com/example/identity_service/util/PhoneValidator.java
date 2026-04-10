package com.example.identity_service.util;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PhoneValidator implements ConstraintValidator<PhoneNumber, String> {
    @Override
    public void initialize(PhoneNumber phoneNumberNo) { //phonenumber la ten annotation
    }

    @Override
    public boolean isValid(String phoneNo, ConstraintValidatorContext context) {
        if(phoneNo == null){
            return false;
        }
        if(phoneNo.matches("\\d{10}$")){
            return true;
        }
        else if(phoneNo.matches("\\d{3}[- .]\\d{3}[- .]\\d{4}$")){
            return true;
        }
        else if(phoneNo.matches("\\d{3}[- .]\\d{3}[- .]\\d{4} x \\d{1,5}$")){
            return true;
        }
        else if(phoneNo.matches("\\d{3}[- .]\\d{3}[- .]\\d{4} ext \\d{3,5}$")){
            return true;
        }
        else {
            return false;
        }
    }
}
