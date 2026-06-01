package com.evaluacion1.demo.repositories;

import com.evaluacion1.demo.entities.OfertaLaboral;
import com.evaluacion1.demo.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OfertaLaboralRepository extends JpaRepository<OfertaLaboral, Long> {

    List<OfertaLaboral> findByCreador(User creador);

    List<OfertaLaboral> findByEstado(String estado);
}
