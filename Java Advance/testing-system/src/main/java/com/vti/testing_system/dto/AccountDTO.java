package com.vti.testing_system.dto;

import com.vti.testing_system.entity.Account;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountDTO {// nơi chứa các trường liên quan đến account dc show ra ngoài
    private Integer id;
    private String username;
    private String fullName;
    private String email;
    private Integer departmentId;
    private String departmentName;
    private Integer positionId;
    private String positionName;

    // constructor
//    public AccountDTO(Account account) {
//        this.id = account.getId();
//        this.username = account.getUsername();
//        this.fullName = account.getFullName();
//        this.email = account.getEmail();
//        if (Objects.nonNull(account.getDepartment())) {
//            this.departmentId = account.getDepartment().getId();
//            this.departmentName = account.getDepartment().getName();
//        }
//        if (Objects.nonNull(account.getPosition())) {
//            this.positionId = account.getPosition().getId();
//            this.positionName = account.getPosition().getName().toString();
//        }
//    }

}
