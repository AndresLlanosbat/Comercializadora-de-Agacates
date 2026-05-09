
package com.aguacates.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.aguacates.model.Usuario;
import com.aguacates.service.AuthService;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private AuthService service;

    @PostMapping("/register")
    public String register(@RequestBody Usuario usuario){
        return service.registrar(usuario);
    }

    @PostMapping("/login")
    public String login(@RequestBody Usuario usuario){
        return service.login(usuario);
    }
}
