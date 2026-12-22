package com.vti.testing_system.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BusinessException extends RuntimeException {// đối tượng trả ra lỗi khi gặp exception
    private Integer status;
    private String message;

}
