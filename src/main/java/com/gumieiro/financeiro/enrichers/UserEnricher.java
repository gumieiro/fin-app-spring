package com.gumieiro.financeiro.enrichers;

import com.gumieiro.financeiro.entitys.AbstractEntity;
import com.gumieiro.financeiro.entitys.User;
import com.gumieiro.financeiro.enums.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class UserEnricher extends AbstractEnricher {
    @Autowired
    PasswordEncoder passwordEncoder;

    public User toCreate(User entity) {
        User user = (User) super.toCreate(entity);
        user.setRole(Role.IS_USER);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return user;
    }
}
