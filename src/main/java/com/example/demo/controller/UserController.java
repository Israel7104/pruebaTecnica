package com.example.demo.controller;


import com.example.demo.DTO.UserDTO;
import com.example.demo.Service.IUserService;
import com.example.demo.Service.TokenService;
import com.example.demo.Service.UserService;
import com.example.demo.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/auth")
public class UserController {

    @Autowired
    private final UserService userService; //Logica de negocio con el usuario
    private final TokenService tokenService; //Gestion de tokens
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserController(UserService userService, TokenService tokenService){
        this.userService = userService;
        this.tokenService = tokenService;
    }


    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserDTO body) {
        if (userService.emailExists(body.getEmail())) {
            return ResponseEntity.badRequest()
                    .body("No funciona");
        }
        userService.userRegister(body);
        String token = tokenService.createToken(body.getEmail());

        return ResponseEntity.ok("{\"token\":\"" + token + "\"}");
    }


    @GetMapping("/user")
    public ResponseEntity<List<UserDTO>> getUser(){
        return ResponseEntity.ok(userService.showUsers());
    }


}
