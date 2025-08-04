package com.gumieiro.financeiro.dtos;

import com.gumieiro.financeiro.entitys.Transaction;
import com.gumieiro.financeiro.enums.TransactionCategory;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record TransactionResponseDTO(
        String id,
        String description,
        LocalDate date,
        TransactionCategory category,
        Integer installment,
        boolean paid,
        Double amount,
        String accountId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        LocalDateTime deletedAt) {

    public TransactionResponseDTO(Transaction record) {
        this(record.getId(), record.getDescription(), record.getDate(), record.getCategory(), record.getInstallment(), record.isPaid(), record.getAmount(), record.getAccount().getId(), record.getCreatedAt(), record.getUpdatedAt(), record.getDeletedAt());
    }
}
