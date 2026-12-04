package com.repository;

import com.entity.Account;

import java.util.List;

public interface IAccountRepository {
    List<Account> findAll();

    List<Account> findByName(String name);

    Account findById(int id);

    void create(Account account);
    void createHQL(Account account);

    void update(Account account, int id);
    void updateHQL(Account account, int id);

    void delete(int id);
    void deleteHQL(int id);
}
