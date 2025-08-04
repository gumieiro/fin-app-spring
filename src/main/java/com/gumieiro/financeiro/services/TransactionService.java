package com.gumieiro.financeiro.services;

import com.gumieiro.financeiro.dtos.FilterTransactionRequestDTO;
import com.gumieiro.financeiro.dtos.TransactionRequestDTO;
import com.gumieiro.financeiro.dtos.TransactionResponseDTO;
import com.gumieiro.financeiro.enrichers.TransactionEnricher;
import com.gumieiro.financeiro.entitys.Account;
import com.gumieiro.financeiro.entitys.Transaction;
import com.gumieiro.financeiro.enums.SearchType;
import com.gumieiro.financeiro.enums.TransactionCategory;
import com.gumieiro.financeiro.mappers.TransactionMapper;
import com.gumieiro.financeiro.repository.TransactionRepository;
import com.gumieiro.financeiro.validators.TransactionValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository repository;
    @Autowired
    private TransactionMapper mapper;
    @Autowired
    private UserService userService;
    @Autowired
    private TransactionValidator validator;
    @Autowired
    private TransactionEnricher enricher;


    // Criar logica com parcelas
    public TransactionResponseDTO create(TransactionRequestDTO requestData) {
        validator.validate(requestData);
        Transaction record = mapper.toEntity(requestData);
        Transaction entity = repository.save((Transaction) enricher.toCreate(record));
        return mapper.toResponseDto(entity);
    }

    // TODO: criar logica com parcelas
    public List<TransactionResponseDTO> bulkCreate(List<TransactionRequestDTO> requestData) throws IllegalArgumentException {
        requestData.forEach(validator::validate);
        return repository.saveAll(
                        requestData.stream()
                                .map(mapper::toEntity)
                                .map(x -> (Transaction) enricher.toCreate(x))
                                .toList()
                ).stream()
                .map(mapper::toResponseDto)
                .toList();
    }

    public TransactionResponseDTO update(TransactionRequestDTO requestData) {
        validator.validateForUpdate(requestData);
        Transaction entity = repository.save(mapper.toEntity(requestData));
        return mapper.toResponseDto(entity);
    }

    public List<TransactionResponseDTO> getTransactions() {
        return repository.findAllByAccountUserIdAndDeletedAtIsNull(getUserId())
                .stream()
                .map(mapper::toResponseDto)
                .toList();
    }

    public void softRemove(String id) {
        Optional<Transaction> optionalRecord = repository.findById(id);
        optionalRecord.orElseThrow().setDeletedAt(LocalDateTime.now());
        repository.save(optionalRecord.get());
    }

    public List<TransactionResponseDTO> getUserTransactionsByDate(LocalDate startDate, LocalDate endDate) {
        return repository
                .findAllByDateBetweenAndAccountUserIdAndDeletedAtIsNull(startDate, endDate, getUserId())
                .stream()
                .map(mapper::toResponseDto)
                .toList();
    }

    public List<TransactionResponseDTO> getFilteredTransactions(FilterTransactionRequestDTO dto) {
        if (dto.type().equals(SearchType.ACCOUNT)) {
            return getUserTransactionsByAccount(dto.account(), dto.startDate(), dto.endDate());
        } else if (dto.type().equals(SearchType.CATEGORY)) {
            return this.getUserTransactionsByCategory(dto.category(), dto.startDate(), dto.endDate());
        } else if (dto.type().equals(SearchType.DATE_BETWEEN)) {
            return this.getUserTransactionsByDate(dto.startDate(), dto.endDate());
        } else {
            throw new IllegalArgumentException("Invalid search type");
        }
    }

    public void hardRemove(String id) {
        repository.deleteById(id);
    }

    public List<TransactionResponseDTO> getUserTransactionsByCategory(TransactionCategory category, LocalDate startDate, LocalDate endDate) {
        return repository
                .findAllByCategoryAndAccountUserIdAndDateBetweenAndDeletedAtIsNull(category, getUserId(), startDate, endDate)
                .stream()
                .map(mapper::toResponseDto)
                .toList();
    }

    public List<TransactionResponseDTO> getUserTransactionsByAccount(Account account, LocalDate startDate, LocalDate endDate) {
        return repository
                .findAllByAccountAndAccountUserIdAndDateBetweenAndDeletedAtIsNull(account, getUserId(), startDate, endDate)
                .stream()
                .map(mapper::toResponseDto)
                .toList();
    }

    private String getUserId() {
        return userService.getLoggedUser().getId();
    }

}