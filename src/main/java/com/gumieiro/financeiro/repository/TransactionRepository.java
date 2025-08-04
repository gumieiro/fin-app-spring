package com.gumieiro.financeiro.repository;

import com.gumieiro.financeiro.entitys.Account;
import com.gumieiro.financeiro.entitys.Transaction;
import com.gumieiro.financeiro.enums.TransactionCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, String> {
    Optional<Transaction> findByIdAndDeletedAtIsNull(String id);

    List<Transaction> findAllByAccountUserIdAndDeletedAtIsNull(String userId);

    List<Transaction> findAllByDateBetweenAndAccountUserIdAndDeletedAtIsNull(LocalDate startDate, LocalDate endDate, String userId);

    List<Transaction> findAllByCategoryAndAccountUserIdAndDateBetweenAndDeletedAtIsNull(TransactionCategory category, String userId, LocalDate startDate, LocalDate endDate);

    List<Transaction> findAllByAccountAndAccountUserIdAndDateBetweenAndDeletedAtIsNull(Account account, String userId, LocalDate startDate, LocalDate endDate);
}
