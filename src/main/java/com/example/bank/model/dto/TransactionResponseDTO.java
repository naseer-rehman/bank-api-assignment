package com.example.bank.model.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record TransactionResponseDTO(
    Long id,
    BigDecimal amount,
    Long fromAccount,
    Long toAccount,
    Instant createdAt
) {
}
