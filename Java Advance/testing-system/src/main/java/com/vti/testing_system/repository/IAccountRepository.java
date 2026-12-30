package com.vti.testing_system.repository;

import com.vti.testing_system.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface  IAccountRepository extends JpaRepository<Account, Integer>, JpaSpecificationExecutor<Account> {

    List<Account> findByFullNameContains(String fullName);

    List<Account> findByDepartmentName(String name);

    Account findByUsername(String username);
    Account findByEmail(String email);

    boolean existsByUsernameAndIdNot(String username, Integer id);

    boolean existsByEmailAndIdNot(String email, Integer id);
    boolean existsByEmail(String email);

    boolean existsByIdAndTokenAndCreatedTokenAfter(Integer id, String token, Date exp);
}
