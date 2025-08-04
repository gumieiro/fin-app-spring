package com.gumieiro.financeiro.services;

import com.gumieiro.financeiro.dtos.LoginRequest;
import com.gumieiro.financeiro.dtos.UserRequestDTO;
import com.gumieiro.financeiro.dtos.UserResponseDTO;
import com.gumieiro.financeiro.enrichers.UserEnricher;
import com.gumieiro.financeiro.entitys.User;
import com.gumieiro.financeiro.enums.Role;
import com.gumieiro.financeiro.mappers.UserMapper;
import com.gumieiro.financeiro.repository.UserRepository;
import com.gumieiro.financeiro.validators.UserValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserService {

    @Autowired
    UserRepository repository;
    @Autowired
    UserMapper mapper;
    @Autowired
    UserValidator validator;

    @Autowired
    UserEnricher enricher;

    public User getLoggedUser() throws RuntimeException {
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return repository.findByEmailAndDeletedAtIsNull(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public UserResponseDTO createUser(LoginRequest request) throws IllegalArgumentException {
        UserRequestDTO dto = mapper.toResponseDTO(request);
        validator.validate(dto);
        User user = mapper.toEntity(dto);
        return mapper.toResponseDTO(repository.save(enricher.toCreate(user)));
    }

    public UserResponseDTO softDelete(UserRequestDTO dto) {
        User user = mapper.toEntity(dto);
        return mapper.toResponseDTO(repository.save((User) enricher.toSoftDelete(user)));
    }
}
