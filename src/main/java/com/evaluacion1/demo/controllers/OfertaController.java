package com.evaluacion1.demo.controllers;

import com.evaluacion1.demo.dto.CreateOfertaRequest;
import com.evaluacion1.demo.entities.Empresa;
import com.evaluacion1.demo.entities.OfertaLaboral;
import com.evaluacion1.demo.entities.User;
import com.evaluacion1.demo.repositories.EmpresaRepository;
import com.evaluacion1.demo.repositories.OfertaLaboralRepository;
import com.evaluacion1.demo.repositories.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/ofertas")
@RequiredArgsConstructor
public class OfertaController {

    private final OfertaLaboralRepository ofertaRepository;
    private final UserRepository userRepository;
    private final EmpresaRepository empresaRepository;

    @PostMapping
    public OfertaLaboral crear(@Valid @RequestBody CreateOfertaRequest request, Authentication auth) {
        User usuario = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario no encontrado"));

        OfertaLaboral.OfertaLaboralBuilder builder = OfertaLaboral.builder()
                .titulo(request.titulo())
                .descripcion(request.descripcion())
                .ubicacion(request.ubicacion())
                .salario(request.salario())
                .tipo(request.tipo())
                .estado("ACTIVA")
                .fechaCreacion(LocalDateTime.now());

        if (request.empresaId() != null) {
            Empresa empresa = empresaRepository.findById(request.empresaId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Empresa no encontrada"));

            if (!empresa.getUsuario().getId().equals(usuario.getId())) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "La empresa no te pertenece");
            }

            builder.empresa(empresa);
        } else {
            builder.creador(usuario);
        }

        return ofertaRepository.save(builder.build());
    }

    @GetMapping
    public List<OfertaLaboral> listarActivas() {
        return ofertaRepository.findByEstado("ACTIVA");
    }

    @GetMapping("/mis-ofertas")
    public List<OfertaLaboral> misOfertas(Authentication auth) {
        User usuario = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario no encontrado"));

        return ofertaRepository.findByCreador(usuario);
    }
}
