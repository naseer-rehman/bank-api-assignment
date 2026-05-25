package com.example.bank.model.dto;

import java.math.BigDecimal;

public record CreateAccountRequestDTO(
        String ownerName,
        BigDecimal balance
) {
}
