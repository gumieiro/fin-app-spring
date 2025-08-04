package com.gumieiro.financeiro.entitys;

import com.gumieiro.financeiro.enums.TransactionCategory;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Table(name = "transactions")
@Entity(name = "transaction")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Transaction extends AbstractEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String description;
    private LocalDate date;
    private TransactionCategory category;
    private Integer installment = 0;
    private boolean paid = false;
    private Double amount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id")
    private Account account;
}
