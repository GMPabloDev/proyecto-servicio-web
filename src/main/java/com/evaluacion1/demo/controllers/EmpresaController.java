package com.evaluacion1.demo.controllers;

import com.evaluacion1.demo.dto.CreateEmpresaRequest;
import com.evaluacion1.demo.entities.Empresa;
import com.evaluacion1.demo.entities.User;
import com.evaluacion1.demo.repositories.EmpresaRepository;
import com.evaluacion1.demo.repositories.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/empresas")
@RequiredArgsConstructor
public class EmpresaController {

    private final EmpresaRepository empresaRepository;
    private final UserRepository userRepository;

    @PostMapping
    public Empresa crear(@Valid @RequestBody CreateEmpresaRequest request, Authentication auth) {
        User usuario = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario no encontrado"));

        Empresa empresa = Empresa.builder()
                .nombre(request.nombre())
                .descripcion(request.descripcion())
                .ubicacion(request.ubicacion())
                .usuario(usuario)
                .build();

        return empresaRepository.save(empresa);
    }

    @GetMapping("/mis-empresas")
    public List<Empresa> misEmpresas(Authentication auth) {
        User usuario = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario no encontrado"));

        return empresaRepository.findByUsuario(usuario);
    }
}
