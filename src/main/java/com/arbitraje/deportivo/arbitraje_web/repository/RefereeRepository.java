package com.arbitraje.deportivo.arbitraje_web.repository;

import com.arbitraje.deportivo.arbitraje_web.entity.Referee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RefereeRepository extends JpaRepository<Referee, Long> {
}