package com.example.bank.service;

import com.example.bank.model.entities.Account;
import com.example.bank.model.entities.Transaction;
import com.example.bank.repository.AccountRepository;
import com.example.bank.repository.TransactionRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class TransactionServiceTest {
    @Autowired
    private TransactionService transactionService;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Test
    void successfulTransferUpdatesBalancesAndSavesTransaction() {
        transactionRepository.deleteAll();
        accountRepository.deleteAll();

        Account alice = Account.builder()
                .ownerName("Alice")
                .balance(new BigDecimal("100.00"))
                .build();

        Account bob = Account.builder()
                .ownerName("Bob")
                .balance(new BigDecimal("50.00"))
                .build();

        Account savedAlice = accountRepository.save(alice);
        Account savedBob = accountRepository.save(bob);

        Transaction transaction = transactionService.transfer(
                savedAlice.getId(),
                savedBob.getId(),
                new BigDecimal("25.00")
        );

        Account updatedAlice = accountRepository.findById(savedAlice.getId()).orElseThrow();
        Account updatedBob = accountRepository.findById(savedBob.getId()).orElseThrow();

        assertThat(updatedAlice.getBalance()).isEqualByComparingTo("75.00");
        assertThat(updatedBob.getBalance()).isEqualByComparingTo("75.00");

        assertThat(transaction.getId()).isNotNull();
        assertThat(transaction.getFromAccount().getId()).isEqualTo(updatedAlice.getId());
        assertThat(transaction.getToAccount().getId()).isEqualTo(updatedBob.getId());
        assertThat(transaction.getAmount()).isEqualByComparingTo("25.00");

        assertThat(transactionRepository.findAll()).hasSize(1);
    }
}
