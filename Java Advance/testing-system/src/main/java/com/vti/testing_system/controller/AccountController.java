package com.vti.testing_system.controller;

import com.vti.testing_system.dto.AccountDTO;
import com.vti.testing_system.entity.Account;
import com.vti.testing_system.form.AccountForm;
import com.vti.testing_system.form.AccountSearchForm;
import com.vti.testing_system.service.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
public class AccountController {

    @Autowired
    private IAccountService accountService; // = new AccountServiceImpl()

    // lay ra toàn bộ account theo phân trang + tìm kiem
    @GetMapping("api/v1/accounts")
    public Page<AccountDTO> findAll(Pageable pageable, AccountSearchForm form) {
        return accountService.findAll(pageable, form);
    }

    // tìm kiem theo id   do id là khóa chính nên chỉ trả về 1 account
    @GetMapping("api/v1/accounts/{id}")//   localhost:8080/api/v1/accounts/1
    public AccountDTO findById(@PathVariable(name = "id") Integer id) {
        return accountService.findById(id);
    }

    // tìm kiem gần đúng theo ten day du   -> có thể trả ra nhiều kết quả nên -> list
    @GetMapping("api/v1/accounts/search")//    localhost:8080/api/v1/accounts/search?fullName=sa
    public List<AccountDTO> findByFullName(@RequestParam(name = "fullName") String fullName) {
        return accountService.findByFullName(fullName);
    }

    // xóa theo id
    @DeleteMapping("api/v1/accounts/{id}")
    public void deleteById(@PathVariable(name = "id") Integer id) {
        accountService.deleteById(id);
    }

    // tạo account
    @PostMapping("api/v1/accounts")
    public void create(@RequestBody AccountForm form) {
        // đưa vào Object account, ko đưa vào id cho nên id sẽ có gtri null
        // nhưng id của account là int(nguyên thủy), nguyên thủy ko chứa dc null
        accountService.create(form);
    }

    // update thông tin account theo id
    @PutMapping("api/v1/accounts/{id}")
    public void update(@PathVariable Integer id
            , @RequestBody AccountForm form) {
        accountService.update(id, form);
    }
}
