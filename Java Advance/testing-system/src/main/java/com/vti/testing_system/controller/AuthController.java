package com.vti.testing_system.controller;

import com.vti.testing_system.form.LoginForm;
import com.vti.testing_system.service.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@CrossOrigin("*")
public class AuthController {


    @Autowired
    private IAccountService accountService;

//    @GetMapping("/api/v1/auth/login")
//    public ResponseEntity<?> login(Principal principal) {
//        return new ResponseEntity<>(accountService.login(principal), HttpStatus.OK);
//    }

    @PostMapping("/api/v1/auth/login")
    public ResponseEntity<?> login(@RequestBody LoginForm form) {
        return new ResponseEntity<>(accountService.login(form), HttpStatus.OK);
    }
}
