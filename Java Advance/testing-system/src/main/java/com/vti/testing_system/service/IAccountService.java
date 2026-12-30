package com.vti.testing_system.service;

import com.vti.testing_system.dto.AccountDTO;
import com.vti.testing_system.dto.LoginDTO;
import com.vti.testing_system.entity.Account;
import com.vti.testing_system.form.AccountForm;
import com.vti.testing_system.form.AccountSearchForm;
import com.vti.testing_system.form.ChangePasswordForm;
import com.vti.testing_system.form.LoginForm;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.security.Principal;
import java.util.List;

public interface IAccountService {
    Page<AccountDTO> findAll(Pageable pageable, AccountSearchForm form);

    AccountDTO findById(Integer id);

    List<AccountDTO> findByFullName(String fullName);

    void deleteById(Integer id);

    void create(AccountForm form);

    void update(Integer id, AccountForm form);

    boolean exitByUsername(String username);

    LoginDTO login(LoginForm form);

    void forgotPassword(String email);

    void changePassword(ChangePasswordForm form);
}
