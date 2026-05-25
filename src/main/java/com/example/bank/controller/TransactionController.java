package com.example.bank.controller;

import com.example.bank.model.dto.CreateTransactionRequestDTO;
import com.example.bank.model.dto.TransactionResponseDTO;
import com.example.bank.model.entities.Transaction;
import com.example.bank.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public List<TransactionResponseDTO> getAllTransactions() {
        return transactionService.getAllTransactions()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @PostMapping
    public TransactionResponseDTO createTransaction(@RequestBody CreateTransactionRequestDTO request) {
        Transaction newTransaction = transactionService.transfer(
                request.fromAccountId(),
                request.toAccountId(),
                request.amount()
        );
        return toResponse(newTransaction);
    }

    @GetMapping("/{id}")
    public TransactionResponseDTO getTransaction(@PathVariable Long id) {
        return toResponse(transactionService.getTransaction(id));
    }

    @GetMapping("/accounts/{accountId}")
    public List<TransactionResponseDTO> getTransactionHistory(@PathVariable Long accountId) {
        return transactionService.getTransactionHistoryForAccount(accountId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private TransactionResponseDTO toResponse(Transaction transaction) {
        return new TransactionResponseDTO(
                transaction.getId(),
                transaction.getAmount(),
                transaction.getFromAccount().getId(),
                transaction.getToAccount().getId(),
                transaction.getCreatedAt()
        );
    }
}
