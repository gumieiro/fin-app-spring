package com.gumieiro.financeiro.validators;

import com.gumieiro.financeiro.dtos.UserRequestDTO;
import com.gumieiro.financeiro.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class UserValidator {
    final String EMAIL_PATTERN = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";
    final String PASSWORD_REGEX = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";

    @Autowired
    UserRepository repository;

    public Boolean confirmPasswordMatches(String password, String confirmPassword) {
        return password.equals(confirmPassword);
    }

    public Boolean isValidEmail(String email) {
        Pattern pattern = Pattern.compile(EMAIL_PATTERN);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    public Boolean isValidPassword(String password) {
        Pattern pattern = Pattern.compile(PASSWORD_REGEX);
        Matcher matcher = pattern.matcher(password);
        return matcher.matches() && password.trim().length() >= 8;
    }

    public void validate(UserRequestDTO dto) throws IllegalArgumentException {
        if (!isValidEmail(dto.email())) {
            throw new IllegalArgumentException("Provide a valid email");
        } else if (repository.findByEmail(dto.email()).isPresent()) {
            throw new RuntimeException("E-mail já cadastrado.");
        } else if (!isValidPassword(dto.password())) {
            throw new IllegalArgumentException("Provide a password with at least 1 uppercase letter, 1 lowercase letter, 1 number and 1 special character");
        } else if (!isValidPassword(dto.confirmation())) {
            throw new IllegalArgumentException("Provide a password confirmation equals to password");
        } else if (!confirmPasswordMatches(dto.password(), dto.confirmation())) {
            throw new IllegalArgumentException("Passwords do not match");
        }
    }

}
