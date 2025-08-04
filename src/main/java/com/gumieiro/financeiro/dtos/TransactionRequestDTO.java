package com.gumieiro.financeiro.dtos;

import com.gumieiro.financeiro.enums.TransactionCategory;
import jakarta.annotation.Nullable;

import java.time.LocalDate;

public record TransactionRequestDTO(
        @Nullable String id,
        String description,
        LocalDate date,
        TransactionCategory category,
        Integer installment,
        boolean paid,
        Double amount,
        String accountId) {
}
