package com.gumieiro.financeiro.controllers;

import com.gumieiro.financeiro.dtos.TransactionRequestDTO;
import com.gumieiro.financeiro.dtos.TransactionResponseDTO;
import com.gumieiro.financeiro.services.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("transaction")
public class TransactionController {

    @Autowired
    private TransactionService service;

    @GetMapping
    public List<TransactionResponseDTO> getTransactions() {
        return service.getTransactions();
    }

    @PostMapping
    public TransactionResponseDTO create(@RequestBody TransactionRequestDTO requestData) {
        return service.create(requestData);
    }

    @PostMapping("/bulk")
    public List<TransactionResponseDTO> create(@RequestBody List<TransactionRequestDTO> requestsData) {
        return service.bulkCreate(requestsData);
    }

    @PutMapping
    public TransactionResponseDTO update(@RequestBody TransactionRequestDTO requestData) {
        return service.update(requestData);
    }

    @DeleteMapping
    public void delete(@RequestBody String id) {
        service.softRemove(id);
    }


}
