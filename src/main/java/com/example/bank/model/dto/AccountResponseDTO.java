package com.example.bank.model.dto;

import java.math.BigDecimal;

public record AccountResponseDTO(
        Long id,
        String ownerName,
        BigDecimal balance
) {
}
