package com.evaluacion1.demo.repositories;

import com.evaluacion1.demo.entities.Empresa;
import com.evaluacion1.demo.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmpresaRepository extends JpaRepository<Empresa, Long> {

    List<Empresa> findByUsuario(User usuario);
}
