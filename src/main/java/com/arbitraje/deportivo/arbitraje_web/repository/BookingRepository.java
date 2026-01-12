package com.arbitraje.deportivo.arbitraje_web.repository;

import com.arbitraje.deportivo.arbitraje_web.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
