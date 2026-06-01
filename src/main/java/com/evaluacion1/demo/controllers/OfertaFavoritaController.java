package com.evaluacion1.demo.controllers;

import com.evaluacion1.demo.entities.OfertaFavorita;
import com.evaluacion1.demo.entities.OfertaLaboral;
import com.evaluacion1.demo.entities.User;
import com.evaluacion1.demo.repositories.OfertaFavoritaRepository;
import com.evaluacion1.demo.repositories.OfertaLaboralRepository;
import com.evaluacion1.demo.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/favoritos")
@RequiredArgsConstructor
public class OfertaFavoritaController {

    private final OfertaFavoritaRepository favoritaRepository;
    private final UserRepository userRepository;
    private final OfertaLaboralRepository ofertaRepository;

    @PostMapping
    public OfertaFavorita agregar(@RequestBody Map<String, Long> body, Authentication auth) {
        Long ofertaId = body.get("ofertaId");
        if (ofertaId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El campo ofertaId es obligatorio");
        }

        User usuario = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario no encontrado"));

        OfertaLaboral oferta = ofertaRepository.findById(ofertaId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Oferta no encontrada"));

        if (favoritaRepository.findByUsuarioAndOferta(usuario, oferta).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "La oferta ya está en favoritos");
        }

        OfertaFavorita favorita = OfertaFavorita.builder()
                .usuario(usuario)
                .oferta(oferta)
                .fecha(LocalDateTime.now())
                .build();

        return favoritaRepository.save(favorita);
    }

    @GetMapping
    public List<OfertaFavorita> listar(Authentication auth) {
        User usuario = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario no encontrado"));

        return favoritaRepository.findByUsuario(usuario);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id, Authentication auth) {
        User usuario = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario no encontrado"));

        OfertaFavorita favorita = favoritaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Favorito no encontrado"));

        if (!favorita.getUsuario().getId().equals(usuario.getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No puedes eliminar el favorito de otro usuario");
        }

        favoritaRepository.delete(favorita);
        return ResponseEntity.noContent().build();
    }
}
