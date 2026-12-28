package com.vti.testing_system.controller;

import com.vti.testing_system.dto.AccountDTO;
import com.vti.testing_system.entity.Account;
import com.vti.testing_system.form.AccountForm;
import com.vti.testing_system.form.AccountSearchForm;
import com.vti.testing_system.service.IAccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin("*")// cho các domain khác call API tới
@Validated
public class AccountController {

//    @Autowired
//    private IAccountService accountService; // = new AccountServiceImpl()

//    private final IAccountService accountService;
//    public AccountController(IAccountService accountService) {
//        this.accountService = accountService;
//    }

    private IAccountService accountService;

    @Autowired
    public void setAccountService(IAccountService accountService) {
        this.accountService = accountService;
    }

    // lay ra toàn bộ account theo phân trang + tìm kiem
    @GetMapping("api/v1/accounts")
    public ResponseEntity<Page<AccountDTO>> findAll(Pageable pageable, AccountSearchForm form) {
        return new ResponseEntity<>(accountService.findAll(pageable, form), HttpStatus.OK);
    }

    // tìm kiem theo id   do id là khóa chính nên chỉ trả về 1 account
    @GetMapping("api/v1/accounts/{id}")//   localhost:8080/api/v1/accounts/1
    public ResponseEntity<AccountDTO> findById(@PathVariable(name = "id") Integer id) {
        return new ResponseEntity<>(accountService.findById(id), HttpStatus.OK);
    }

    // tìm kiem gần đúng theo ten day du   -> có thể trả ra nhiều kết quả nên -> list
    @GetMapping("api/v1/accounts/search")//    localhost:8080/api/v1/accounts/search?fullName=sa
    public ResponseEntity<List<AccountDTO>> findByFullName(@RequestParam(name = "fullName") String fullName) {
        return new ResponseEntity<>(accountService.findByFullName(fullName), HttpStatus.OK);
    }

    // xóa theo id
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    @DeleteMapping("api/v1/accounts/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable(name = "id") Integer id) {
        accountService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    // tạo account
    @PostMapping("api/v1/accounts")
    public ResponseEntity<Void> create(@RequestBody @Valid AccountForm form) {
        // đưa vào Object account, ko đưa vào id cho nên id sẽ có gtri null
        // nhưng id của account là int(nguyên thủy), nguyên thủy ko chứa dc null
        accountService.create(form);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    // update thông tin account theo id
    @PutMapping("api/v1/accounts/{id}")
    public ResponseEntity<Void> update(@PathVariable Integer id
            , @RequestBody AccountForm form) {
        accountService.update(id, form);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
