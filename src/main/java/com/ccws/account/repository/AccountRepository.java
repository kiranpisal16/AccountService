package com.ccws.account.repository;

import com.ccws.account.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountRepository extends JpaRepository<Account,Long>
{
    boolean existsByAccountNumber(String accountNumber);

    List<Account> getAccountsById(Long id);
}
