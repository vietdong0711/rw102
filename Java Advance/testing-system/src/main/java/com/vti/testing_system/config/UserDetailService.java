package com.vti.testing_system.config;

import com.vti.testing_system.entity.Account;
import com.vti.testing_system.repository.IAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailService implements UserDetailsService {

    @Autowired
    private IAccountRepository accountRepository;

    @Override// lấy ra thông tin account theo username người dùng đưa vào
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Account account = accountRepository.findByUsername(username);
        if (account == null) {
            throw new UsernameNotFoundException("Username not found");
        }
        // đối tượng user này sẽ được lưu lại ở SecurityContextHolder
        return new User(username, account.getPassword(), AuthorityUtils.createAuthorityList(account.getRole().name()));
    }
}
