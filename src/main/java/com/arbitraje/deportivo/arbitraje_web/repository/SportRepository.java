package com.arbitraje.deportivo.arbitraje_web.repository;

import com.arbitraje.deportivo.arbitraje_web.entity.Sport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SportRepository extends JpaRepository<Sport, Long> {

    Optional<Sport> findByNombreIgnoreCase(String nombre);
}
