package com.example.bank.controller;

import com.example.bank.model.dto.AccountResponseDTO;
import com.example.bank.model.dto.CreateAccountRequestDTO;
import com.example.bank.model.entities.Account;
import com.example.bank.service.AccountService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping
    public List<AccountResponseDTO> getAllAccounts() {
        return accountService.getAllAccounts()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @PostMapping
    public AccountResponseDTO createAccount(@RequestBody CreateAccountRequestDTO request) {
        Account newAccount = accountService.createAccount(
                request.ownerName(),
                request.balance()
        );
        return toResponse(newAccount);
    }

    @GetMapping("/{id}")
    public AccountResponseDTO getAccount(@PathVariable Long id) {
        Account account = accountService.getAccount(id);
        return toResponse(account);
    }

    private AccountResponseDTO toResponse(Account account) {
        return new AccountResponseDTO(
                account.getId(),
                account.getOwnerName(),
                account.getBalance()
        );
    }
}
