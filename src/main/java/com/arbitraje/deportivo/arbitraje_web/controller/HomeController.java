package com.arbitraje.deportivo.arbitraje_web.controller;

import com.arbitraje.deportivo.arbitraje_web.repository.ClientRepository;
import com.arbitraje.deportivo.arbitraje_web.repository.RefereeRepository;
import com.arbitraje.deportivo.arbitraje_web.repository.SportRepository;
import com.arbitraje.deportivo.arbitraje_web.repository.TestimonialRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final SportRepository sportRepository;
    private final RefereeRepository refereeRepository;
    private final ClientRepository clientRepository;
    private final TestimonialRepository testimonialRepository;

    public HomeController(SportRepository sportRepository,
                          RefereeRepository refereeRepository,
                          ClientRepository clientRepository,
                          TestimonialRepository testimonialRepository) {

        this.sportRepository = sportRepository;
        this.refereeRepository = refereeRepository;
        this.clientRepository = clientRepository;
        this.testimonialRepository = testimonialRepository;
    }

    @GetMapping("/")
    public String index(Model model) {

        // Cargamos todo lo necesario para el landing
        model.addAttribute("sports", sportRepository.findAll());
        model.addAttribute("referees", refereeRepository.findAll());
        model.addAttribute("clients", clientRepository.findAll());
        model.addAttribute("testimonials", testimonialRepository.findAll());

        return "index"; // templates/index.html
    }

    // Por si alguien entra a /inicio, lo mandamos al landing
    @GetMapping("/inicio")
    public String inicioRedirect() {
        return "redirect:/";
    }
}

