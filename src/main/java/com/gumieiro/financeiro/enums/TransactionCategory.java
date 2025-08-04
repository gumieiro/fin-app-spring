package com.gumieiro.financeiro.enums;

import lombok.Getter;

@Getter
public enum TransactionCategory {
    FIXED(1, "OUT"),
    VARIABLE(2, "OUT"),
    THIRD_PARTY(3, "OUT"),
    EARNS(4, "IN");

    private final int value;
    private final String direction;

    TransactionCategory(int value, String direction) {
        this.value = value;
        this.direction = direction;
    }
}
