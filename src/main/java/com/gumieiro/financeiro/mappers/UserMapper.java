package com.gumieiro.financeiro.mappers;

import com.gumieiro.financeiro.dtos.LoginRequest;
import com.gumieiro.financeiro.dtos.UserRequestDTO;
import com.gumieiro.financeiro.dtos.UserResponseDTO;
import com.gumieiro.financeiro.entitys.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(UserRequestDTO dto);

    UserResponseDTO toResponseDTO(User user);

    UserRequestDTO toResponseDTO(LoginRequest dto);
}
