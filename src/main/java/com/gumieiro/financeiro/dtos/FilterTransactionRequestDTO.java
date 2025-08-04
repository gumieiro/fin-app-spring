package com.gumieiro.financeiro.dtos;

import com.gumieiro.financeiro.entitys.Account;
import com.gumieiro.financeiro.enums.SearchType;
import com.gumieiro.financeiro.enums.TransactionCategory;

import java.time.LocalDate;

public record FilterTransactionRequestDTO(
        SearchType type,
        LocalDate startDate,
        LocalDate endDate,
        TransactionCategory category,
        Account account
) {

}
