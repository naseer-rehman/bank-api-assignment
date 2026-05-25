package com.example.bank.model.dto;

import java.math.BigDecimal;

public record CreateTransactionRequestDTO(
        Long fromAccountId,
        Long toAccountId,
        BigDecimal amount
) {
}
