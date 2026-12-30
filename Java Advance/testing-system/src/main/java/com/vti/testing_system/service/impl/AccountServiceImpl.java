package com.vti.testing_system.service.impl;

import com.vti.testing_system.config.JwtUtils;
import com.vti.testing_system.dto.AccountDTO;
import com.vti.testing_system.dto.LoginDTO;
import com.vti.testing_system.entity.Account;
import com.vti.testing_system.entity.Department;
import com.vti.testing_system.entity.Position;
import com.vti.testing_system.enums.Role;
import com.vti.testing_system.exception.BusinessException;
import com.vti.testing_system.form.AccountForm;
import com.vti.testing_system.form.AccountSearchForm;
import com.vti.testing_system.form.LoginForm;
import com.vti.testing_system.repository.IAccountRepository;
import com.vti.testing_system.repository.IDepartmentRepository;
import com.vti.testing_system.repository.IPositionRepository;
import com.vti.testing_system.service.IAccountService;
import com.vti.testing_system.specification.AccountCustomSpecification;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.List;
import java.util.Objects;

@Service
public class AccountServiceImpl implements IAccountService {

    @Autowired
    private IAccountRepository accountRepository;

    @Autowired
    private IDepartmentRepository departmentRepository;

    @Autowired
    private IPositionRepository positionRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private MessageSource messageSource;// đối tượng này để đọc file .properties

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // key: là key ở .properties, args mảng để truyển tham số vào
    private String getMessage(String key, Object... args) {
        String fallback;// nesu ko tìm ra key thì se tra 1 message la thieu dữ liẹu
        if ("vi".equals(LocaleContextHolder.getLocale().getLanguage())) {
            fallback = "Thông báo không xác định";
        } else {
            fallback = "Unknown message";
        }
        // lấy message từ file .properties
        return messageSource.getMessage(key, args, fallback, LocaleContextHolder.getLocale());
    }

    @Override
    public Page<AccountDTO> findAll(Pageable pageable, AccountSearchForm form) {
        // xử ly dkien
        Specification<Account> where = Specification.unrestricted();// khởi tạo where 1 = 1
        if (form.getEmail() != null && !form.getEmail().isBlank()) {// nếu email khác null và có giá trị
            AccountCustomSpecification searchEmail = new AccountCustomSpecification("email", form.getEmail());// email like %...%
            where = where.and(searchEmail);
        }
        if (form.getFullName() != null && !form.getFullName().isBlank()) {
            AccountCustomSpecification searchFullName = new AccountCustomSpecification("fullName", form.getFullName());// fullName like %...%
            where = where.and(searchFullName);
        }
        if (form.getUsername() != null && !form.getUsername().isBlank()) {
            AccountCustomSpecification searchUsername = new AccountCustomSpecification("username", form.getUsername());// username like %...%
            where = where.and(searchUsername);
        }
        if (form.getDepartmentId() != null && form.getDepartmentId() > 0) {
            AccountCustomSpecification searchDepartment = new AccountCustomSpecification("departmentId", form.getDepartmentId());// username like %...%
            where = where.and(searchDepartment);
        }
        if (form.getPositionId() != null && form.getPositionId() > 0) {
            AccountCustomSpecification searchPosition = new AccountCustomSpecification("positionId", form.getPositionId());// username like %...%
            where = where.and(searchPosition);
        }

        // tìm các phần tử theo phân trang
        Page<Account> accountPage = accountRepository.findAll(where, pageable);

        // chuyển từ Page<Account>   ->    Page<AccountDTO>
        return accountPage.map(acc -> modelMapper.map(acc, AccountDTO.class));
    }

    @Override
    public AccountDTO findById(Integer id) {
        Account account = accountRepository.findById(id).orElse(null);
        if (Objects.nonNull(account)) {
            AccountDTO dto = modelMapper.map(account, AccountDTO.class);
            return dto;
        }
        return null;
    }

    @Override
    public List<AccountDTO> findByFullName(String fullName) {
        List<Account> accounts = accountRepository.findByFullNameContains(fullName);
        // chuyển từ list<Account> -> list<AccountDTO>
        List<AccountDTO> accountDTOS = accounts.stream().map(acc -> modelMapper.map(acc, AccountDTO.class)).toList();
        return accountDTOS;
    }

    @Override
    public void deleteById(Integer id) {
        accountRepository.deleteById(id);
    }

    @Override
    public void create(AccountForm form) {
        // tạo ra 1 account từ form
        Account account = new Account();
        if (accountRepository.existsByUsernameAndIdNot(form.getUsername(), null)) {
            throw new BusinessException(500, getMessage("account.createOrUpdate.username.exist"));
        }

        if (accountRepository.existsByEmailAndIdNot(form.getEmail(), null)) {
            throw new BusinessException(500, getMessage("account.createOrUpdate.email.exist"));
        }

        account.setUsername(form.getUsername());
        account.setFullName(form.getFullName());
        account.setEmail(form.getEmail());
        account.setRole(Role.USER);
        account.setPassword(passwordEncoder.encode("123456"));//123456
//        passwordEncoder.matches("123456", "$2a$12$S9ex3yhclk6olJvjlMZ6K.YwRWUUN/mVhphLAg5lRKijtNG6kKxU.");
        //department, position  tìm theo id đưa vao o form
        if (form.getDepartmentId() != null) {
            Department department = departmentRepository.findById(form.getDepartmentId()).orElse(null);
            if (department != null) {
                account.setDepartment(department);
            } else {
                throw new BusinessException(500, getMessage("account.createOrUpdate.departmentId.notExist"));
            }
        }
        if (form.getPositionId() != null) {
            Position position = positionRepository.findById(form.getPositionId()).orElse(null);
            if (position != null) {
                account.setPosition(position);
            } else {
                throw new BusinessException(500, getMessage("account.createOrUpdate.positionId.notExist"));
            }
        }
        // lưu lại
        accountRepository.save(account);// tạo mới
    }

    @Override
    public void update(Integer id, AccountForm form) {
        // kiểm tra xem account có id đưa vào có tồn tại ko?
        if (accountRepository.existsById(id)) {
            Account account = accountRepository.findById(id).get();// tìm account

            if (accountRepository.existsByUsernameAndIdNot(form.getUsername(), id)) {
                throw new BusinessException(500, getMessage("account.createOrUpdate.username.exist"));
            }

            if (accountRepository.existsByEmailAndIdNot(form.getEmail(), id)) {
                throw new BusinessException(500, getMessage("account.createOrUpdate.email.exist"));
            }

            account.setUsername(form.getUsername());
            account.setFullName(form.getFullName());
            account.setEmail(form.getEmail());
            //department, position  tìm theo id đưa vao o form
            if (form.getDepartmentId() != null) {
                Department department = departmentRepository.findById(form.getDepartmentId()).orElse(null);
                if (department != null) {
                    account.setDepartment(department);
                } else {
                    throw new BusinessException(500, getMessage("account.createOrUpdate.departmentId.notExist"));
                }
            }
            if (form.getPositionId() != null) {
                Position position = positionRepository.findById(form.getPositionId()).orElse(null);
                if (position != null) {
                    account.setPosition(position);
                } else {
                    throw new BusinessException(500, getMessage("account.createOrUpdate.positionId.notExist"));
                }
            }
            // lưu lại
            accountRepository.save(account);// update
        } else {
            throw new BusinessException(500, getMessage("account.createOrUpdate.id.notExist"));
        }
    }

    // CHECK USERNAM TON TAI
    public boolean exitByUsername(String username) {
        return accountRepository.existsByUsernameAndIdNot(username, null);
    }

    @Override
    public LoginDTO login(LoginForm form) {
        // kiểm tra tài khoản + passwrod
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(form.getUsername(), form.getPassword()));

        Account account = accountRepository.findByUsername(form.getUsername());
        String token = jwtUtils.generateToken(form.getUsername());
        return new LoginDTO(token, account.getRole().name());
    }

//    @Override
//    public AccountDTO login(Principal principal) {
//        String username = principal.getName();
//
//        Account account = accountRepository.findByUsername(username);
//        return modelMapper.map(account, AccountDTO.class);
//    }



}
