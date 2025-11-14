package com.semillero.test1.controller;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.semillero.test1.Jwt.JwtUtil;
import com.semillero.test1.exception.ValidatedRequestException;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        // Aquí deberías validar el usuario y contraseña contra tu base de datos o sistema
        if ("user".equals(username) && "admin".equals(password)) {
            return jwtUtil.generateToken(username);
        }
        throw new ValidatedRequestException("Credenciales inválidas");
    }


}
