package com.ccws.account.service;

import com.ccws.account.entity.Account;
import com.ccws.account.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AccountService
{
    @Autowired
    private AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

       public Account createAccount(Account account)
        {
            accountRepository.existsByAccountNumber(account.getAccountNumber());
            return accountRepository.save(account);
        }

        public Account getAccountById(Long id)
        {
            accountRepository.findById(id);
            return accountRepository.findById(id).orElseThrow(()->
                    new ResponseStatusException
                    (HttpStatus.NOT_FOUND, "Account not found with ID: " + id));
        }

        public List<Account> getAllAccount()
        {
            return accountRepository.findAll();

        }

        public Account updateAccount(Long id, Account updateAccount)
        {
            Account existAccount = getAccountById(id);

            existAccount.setCardHolderName(updateAccount.getCardHolderName());
            existAccount.setAccountType(updateAccount.getAccountType());
            existAccount.setAvailableBalance(updateAccount.getAvailableBalance());
            existAccount.setCreditLimit(updateAccount.getCreditLimit());
            existAccount.setStatus(updateAccount.getStatus());

            return accountRepository.save(existAccount);
        }

        public void delete(Long id)
        {
            Account existAccount= getAccountById(id);
             accountRepository.delete(existAccount);
        }

    }


