package com.gumieiro.financeiro.enums;

import lombok.Getter;

@Getter
public enum Role {
    IS_ADMIN(0),
    IS_USER(1);
    private final int value;

    Role(int value) {
        this.value = value;
    }
}
