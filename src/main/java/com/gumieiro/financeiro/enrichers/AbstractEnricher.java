package com.gumieiro.financeiro.enrichers;

import com.gumieiro.financeiro.entitys.AbstractEntity;
import com.gumieiro.financeiro.entitys.User;

import java.time.LocalDateTime;

public abstract class AbstractEnricher {
    public AbstractEntity toCreate(AbstractEntity entity) {
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
        return entity;
    }

    public AbstractEntity toUpdate(AbstractEntity entity) {
        entity.setUpdatedAt(LocalDateTime.now());
        return entity;
    }

    public AbstractEntity toSoftDelete(AbstractEntity entity) {
        entity.setDeletedAt(LocalDateTime.now());
        return entity;
    }
}
