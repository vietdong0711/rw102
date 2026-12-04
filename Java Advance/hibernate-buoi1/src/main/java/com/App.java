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
        account.setUsername("admin22");
        account.setEmail("admin22@gmail.com");
        account.setFullName("admin22");
        account.setDepartment(department);

//        accountRepository.createHQL(account);




//        List<Account> accounts = accountRepository.findAll();
//        for (Account acc : accounts) {
//            System.out.println(acc);
//        }

        List<Department> departments = departmentRepository.findAll();
        for (Department dep : departments) {
            System.out.println(dep);
        }

    }
}
