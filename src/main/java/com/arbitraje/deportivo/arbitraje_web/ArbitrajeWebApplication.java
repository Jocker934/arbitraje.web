package com.arbitraje.deportivo.arbitraje_web;

import com.arbitraje.deportivo.arbitraje_web.entity.Sport;
import com.arbitraje.deportivo.arbitraje_web.repository.SportRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ArbitrajeWebApplication {

    public static void main(String[] args) {
        SpringApplication.run(ArbitrajeWebApplication.class, args);
    }

    // 🔹 Seeder simple para Fútbol, Vóley y Básquet
    @Bean
    public CommandLineRunner initSports(SportRepository sportRepository) {
        return args -> {

            if (sportRepository.count() == 0) {
                Sport futbol = new Sport(
                        "Fútbol",
                        "Arbitraje para fútbol 11, fútbol 7 y fulbito, ideal para ligas, campeonatos relámpago y torneos internos."
                );
                Sport voley = new Sport(
                        "Vóley",
                        "Arbitraje para torneos recreativos, mixtos y escolares, con control de sets y rotaciones."
                );
                Sport basket = new Sport(
                        "Básquet",
                        "Arbitraje para ligas y campeonatos de básquet, con control de faltas personales y de equipo."
                );

                sportRepository.save(futbol);
                sportRepository.save(voley);
                sportRepository.save(basket);
            }
        };
    }
}
