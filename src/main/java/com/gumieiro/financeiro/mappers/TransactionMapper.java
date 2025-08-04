package com.gumieiro.financeiro.mappers;

import com.gumieiro.financeiro.dtos.TransactionRequestDTO;
import com.gumieiro.financeiro.dtos.TransactionResponseDTO;
import com.gumieiro.financeiro.entitys.Account;
import com.gumieiro.financeiro.entitys.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.Optional;

@Mapper(componentModel = "spring")
public interface TransactionMapper {
    @Mapping(source = "accountId", target = "account", qualifiedByName = "mapAccount")
    Transaction toEntity(TransactionRequestDTO dto);

    @Mapping(source = "account", target = "accountId", qualifiedByName = "mapAccountId")
    TransactionResponseDTO toResponseDto(Transaction entity);

    @Named("mapAccount")
    default Account mapAccount(String accountId) {
        return Optional.ofNullable(accountId)
                .map(id -> {
                    Account account = new Account();
                    account.setId(id);
                    return account;
                })
                .orElse(null);
    }

    @Named("mapAccountId")
    default String mapAccountId(Account account) {
        return Optional.of(account).map(Account::getId).orElse(null);
    }
}
