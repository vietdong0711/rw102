package com.vti.testing_system.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalHandlerException {

    @ExceptionHandler(BusinessException.class)// nhận biết hàm này xử lý cho ex nào
    public ResponseEntity<?> businessExceptionHandler(BusinessException ex) {
        // đối tượng trả ra khi gặp lỗi
        Map<String, String> errors = new HashMap<>();
        errors.put("status", String.valueOf(ex.getStatus()));
        errors.put("message", ex.getMessage());

        return new ResponseEntity<>(errors, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)// nhận biết hàm này xử lý cho ex nào
    public ResponseEntity<?> methodArgumentNotValidExceptionHandler(MethodArgumentNotValidException ex) {
        // đối tượng trả ra khi gặp lỗi
        Map<String, String> errors = new HashMap<>();
        errors.put("status", "400");
        for (ObjectError e:ex.getBindingResult().getAllErrors()) {
            String fieldName = ((FieldError) e).getField();
            String message = e.getDefaultMessage();
            errors.put(fieldName, message);
        }
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)// nếu như ko có exception nào ở trên liên quan thì rơi vào
    public ResponseEntity<?> exceptionHandler(Exception ex) {
        // đối tượng trả ra khi gặp lỗi
        Map<String, String> errors = new HashMap<>();
        errors.put("status", "500");
        errors.put("message", ex.getMessage());

        return new ResponseEntity<>(errors, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
