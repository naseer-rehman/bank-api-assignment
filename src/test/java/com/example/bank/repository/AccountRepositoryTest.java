package com.example.bank.repository;

import com.example.bank.model.entities.Account;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class AccountRepositoryTest {
    @Autowired
    private AccountRepository accountRepository;

    @Test
    void savesAccount() {
        Account account = Account.builder()
                .ownerName("Naseer")
                .balance(new BigDecimal("100.00"))
                .build();
        Account savedAccount = accountRepository.save(account);
        assertThat(savedAccount.getId()).isNotNull();
    }
}
