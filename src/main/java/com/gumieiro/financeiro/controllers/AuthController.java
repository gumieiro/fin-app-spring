package com.gumieiro.financeiro.controllers;

import com.gumieiro.financeiro.configs.UserPrincipal;
import com.gumieiro.financeiro.dtos.AuthResponse;
import com.gumieiro.financeiro.dtos.LoginRequest;
import com.gumieiro.financeiro.dtos.UserResponseDTO;
import com.gumieiro.financeiro.entitys.User;
import com.gumieiro.financeiro.services.JwtService;
import com.gumieiro.financeiro.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );

        User user = ((UserPrincipal) authentication.getPrincipal()).getUser();
        String token = jwtService.generateToken(user);
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@RequestBody LoginRequest user) {
        UserResponseDTO created = userService.createUser(user);
        return ResponseEntity.ok(created);
    }
}
