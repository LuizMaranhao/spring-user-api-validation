package com.example.demo.controller;

import com.example.demo.dto.UsuarioDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    // Endpoint POST para criação de usuário
    // @Valid ativa as anotações do UsuarioDTO
    @PostMapping
    public ResponseEntity<UsuarioDTO> criar(@RequestBody @Valid UsuarioDTO usuario) {
        // Retornamos 201 Created para garantir a semântica correta e idempotência simulada
        return ResponseEntity.status(HttpStatus.CREATED).body(usuario);
    }
}
