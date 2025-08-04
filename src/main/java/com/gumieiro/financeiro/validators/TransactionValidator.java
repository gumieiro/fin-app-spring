package com.gumieiro.financeiro.validators;

import com.gumieiro.financeiro.dtos.TransactionRequestDTO;
import com.gumieiro.financeiro.enums.TransactionCategory;
import com.gumieiro.financeiro.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class TransactionValidator {
    @Autowired
    private TransactionRepository transactionRepository;

    public void validate(TransactionRequestDTO dto) throws IllegalArgumentException {
        if (dto.description().trim().isEmpty()) {
            throw new IllegalArgumentException("The description field is required");
        } else if (dto.date() == null) {
            throw new IllegalArgumentException("The date field is required");
        } else if (Arrays.stream(TransactionCategory.values()).noneMatch(value -> value.equals(dto.category()))) {
            throw new IllegalArgumentException("The field cateogry is required and must be valid");
        } else if (dto.installment() == null) {
            throw new IllegalArgumentException("The date field is required");
        } else if (dto.amount() == null || dto.amount().isNaN() || dto.amount() > 0) {
            throw new IllegalArgumentException("The field amount is required and must be bigger than 0");
        } else if (dto.accountId() == null) {
            throw new IllegalArgumentException("The field accountId is required");
        }
    }

    public void validateForUpdate(TransactionRequestDTO dto) throws IllegalArgumentException {
        if (dto.id().trim().isEmpty()) {
            throw new IllegalArgumentException("The id field is required");
        }
        if (transactionRepository.findByIdAndDeletedAtIsNull(dto.id()).isEmpty()) {
            throw new IllegalArgumentException("Record not found");
        }
        validate(dto);
    }
}
