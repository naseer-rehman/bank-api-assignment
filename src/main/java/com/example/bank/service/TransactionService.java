package com.example.bank.service;

import com.example.bank.exception.AccountNotFoundException;
import com.example.bank.exception.InsufficientFundsException;
import com.example.bank.exception.InvalidTransactionException;
import com.example.bank.exception.TransactionNotFoundException;
import com.example.bank.model.entities.Account;
import com.example.bank.model.entities.Transaction;
import com.example.bank.repository.AccountRepository;
import com.example.bank.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public TransactionService(TransactionRepository transactionRepository, AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }

    @Transactional
    public Transaction transfer(Long fromAccountId, Long toAccountId, BigDecimal amount) {
        if (fromAccountId.equals((toAccountId))) {
            throw new InvalidTransactionException("Cannot transfer to the same account");
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidTransactionException("Cannot transfer a negative amount");
        }

        Optional<Account> fromAccountSearchResult = accountRepository.findById(fromAccountId);
        Optional<Account> toAccountSearchResult = accountRepository.findById(toAccountId);

        if (fromAccountSearchResult.isEmpty()) {
            throw new AccountNotFoundException(fromAccountId);
        }

        if (toAccountSearchResult.isEmpty()) {
            throw new AccountNotFoundException(toAccountId);
        }

        Account fromAccount = fromAccountSearchResult.get();
        Account toAccount = toAccountSearchResult.get();

        if (fromAccount.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFundsException("Insufficient funds");
        }

        fromAccount.subtractBalance(amount);
        toAccount.addBalance(amount);

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        Transaction transaction = Transaction.builder()
                .fromAccount(fromAccount)
                .toAccount(toAccount)
                .amount(amount)
                .createdAt(Instant.now())
                .build();

        return transactionRepository.save(transaction);
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public Transaction getTransaction(Long id) {
        Optional<Transaction> transactionSearchResult = transactionRepository.findById(id);
        if (transactionSearchResult.isEmpty()) {
            throw new TransactionNotFoundException(id);
        }
        return transactionSearchResult.get();
    }

    public List<Transaction> getTransactionHistoryForAccount(Long accountId) {
        Optional<Account> accountSearchResult = accountRepository.findById(accountId);
        if (accountSearchResult.isEmpty()) {
            throw new AccountNotFoundException(accountId);
        }
        return transactionRepository.findTransactionHistoryForAccount(accountId);
    }
}
