package com.evaluacion1.demo.repositories;

import com.evaluacion1.demo.entities.OfertaFavorita;
import com.evaluacion1.demo.entities.OfertaLaboral;
import com.evaluacion1.demo.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OfertaFavoritaRepository extends JpaRepository<OfertaFavorita, Long> {

    List<OfertaFavorita> findByUsuario(User usuario);

    Optional<OfertaFavorita> findByUsuarioAndOferta(User usuario, OfertaLaboral oferta);
}
