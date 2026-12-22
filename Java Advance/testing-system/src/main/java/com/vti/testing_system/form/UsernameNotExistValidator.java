package com.vti.testing_system.form;

import com.vti.testing_system.service.IAccountService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;

public class UsernameNotExistValidator implements ConstraintValidator<UsernameNotExist, String> {

    @Autowired
    private IAccountService accountService;

    @Override
    public boolean isValid(String username, ConstraintValidatorContext context) {
        // goi den DB dẻ chck dữ liẹu
        if (username.isEmpty()) {
            return true;
        }
        return !accountService.exitByUsername(username);
    }
}
