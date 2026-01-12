package com.arbitraje.deportivo.arbitraje_web.repository;

import com.arbitraje.deportivo.arbitraje_web.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}