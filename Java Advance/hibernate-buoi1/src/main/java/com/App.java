package com;

import com.entity.Account;
import com.entity.Department;
import com.repository.IAccountRepository;
import com.repository.IDepartmentRepository;
import com.repository.impl.AccountRepositoryImpl;
import com.repository.impl.DepartmentRepositoryImpl;

import java.util.List;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        IDepartmentRepository departmentRepository = new DepartmentRepositoryImpl();
        IAccountRepository accountRepository = new AccountRepositoryImpl();

//        List<Department> departments = departmentRepository.findAll();
//        List<Account> accounts = accountRepository.findAll();
//
//
//        for (Account account : accounts) {
//            System.out.println(account);
//        }
        Department department = departmentRepository.findById(1);
        Account account = new Account();
        account.setUsername("admin1");
        account.setEmail("admin1@gmail.com");
        account.setFullName("admin1");
        account.setDepartment(department);

        accountRepository.create(account);

        List<Account> accounts = accountRepository.findAll();
        for (Account acc : accounts) {
            System.out.println(acc);
        }
    }
}
