package com.vti.testing_system.form;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountForm {

    @NotBlank(message = "{account.createOrUpdate.username.notBlank}")//bắt buộc phải có giá trị khác dấu " "
    @Length(min = 6, max = 100, message = "{account.createOrUpdate.username.length}")
//    @UsernameNotExist
    private String username;

    @NotBlank(message = "{account.createOrUpdate.fullName.notBlank}")
    @Length(min = 6, max = 100, message = "{account.createOrUpdate.fullName.length}")
    private String fullName;

    @NotBlank(message = "{account.createOrUpdate.email.notBlank}")
    @Length(min = 6, max = 100, message = "{account.createOrUpdate.email.length}")
//    @Email(message = "The email is not in the correct format.")
    @Pattern(regexp = "^[a-zA-Z0-9_.+-]+@[a-zA-Z0-9-]+\\.[a-zA-Z0-9-.]+$", message = "{account.createOrUpdate.email.pattern}")
    private String email;

    @NotNull(message = "{account.createOrUpdate.departmentId.notNull}")
    @Positive(message = "{account.createOrUpdate.departmentId.positive}")
    private Integer departmentId;

    @NotNull(message = "{account.createOrUpdate.positionId.notNull}")
    @Positive(message = "{account.createOrUpdate.positionId.positive}")
    private Integer positionId;
}