package com.gumieiro.financeiro.controllers;

import com.gumieiro.financeiro.dtos.FilterTransactionRequestDTO;
import com.gumieiro.financeiro.dtos.TransactionResponseDTO;
import com.gumieiro.financeiro.services.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("transaction/filter")
public class FilteredTransactionController {

    @Autowired
    private TransactionService transactionService;


    @GetMapping
    public List<TransactionResponseDTO> getFilteredTransactions(@ModelAttribute FilterTransactionRequestDTO request) {
        return transactionService.getFilteredTransactions(request);
    }
}
