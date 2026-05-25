package com.example.bank.service;

import com.example.bank.exception.AccountNotFoundException;
import com.example.bank.model.entities.Account;
import com.example.bank.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService {
    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account createAccount(String ownerName, BigDecimal initialBalance) {
        Account newAccount = Account.builder()
                .ownerName(ownerName)
                .balance(initialBalance)
                .build();
        return accountRepository.save(newAccount);
    }

    public Account getAccount(Long id) {
        Optional<Account> result = accountRepository.findById(id);
        if (result.isEmpty()) {
            throw new AccountNotFoundException(id);
        }
        return result.get();
    }

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }
}
