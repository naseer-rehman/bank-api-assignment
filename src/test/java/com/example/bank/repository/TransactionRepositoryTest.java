package com.example.bank.repository;

import com.example.bank.model.Account;
import com.example.bank.model.Transaction;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class TransactionRepositoryTest {
    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Test
    void saveTransaction() {
        Account accountA = Account.builder()
                .ownerName("A")
                .balance(new BigDecimal("100.00"))
                .build();
        accountRepository.save(accountA);

        Account accountB = Account.builder()
                .ownerName("B")
                .balance(new BigDecimal("100.00"))
                .build();
        accountRepository.save(accountB);

        Transaction transaction = Transaction.builder()
                .fromAccount(accountA)
                .toAccount(accountB)
                .amount(new BigDecimal("50.00"))
                .createdAt(Instant.now())
                .build();
        Transaction saved = transactionRepository.save(transaction);
        assertThat(saved.getId()).isNotNull();
    }
}
