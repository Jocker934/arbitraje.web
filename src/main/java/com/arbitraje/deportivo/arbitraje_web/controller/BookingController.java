package com.arbitraje.deportivo.arbitraje_web.controller;

import com.arbitraje.deportivo.arbitraje_web.service.EmailService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookingController {

    private final EmailService emailService;

    public BookingController(EmailService emailService) {
        this.emailService = emailService;
    }

    // GET /solicitud  -> muestra el formulario
    @GetMapping("/solicitud")
    public String mostrarFormulario(Model model) {
        // si necesitas pasar algo al modelo, hazlo aquí
        return "solicitud";  // usa la plantilla solicitud.html
    }

    // POST /solicitud -> procesa el formulario y envía correo
    @PostMapping("/solicitud")
     public String procesarSolicitud(
        @RequestParam String nombre,
        @RequestParam String email,
        @RequestParam String telefono,
        @RequestParam(required = false) String organizacion,
        @RequestParam String deporte,
        @RequestParam(required = false) String tipoEvento,
        @RequestParam(required = false) String fecha,
        @RequestParam(required = false) String horario,
        @RequestParam String lugar,
        @RequestParam(required = false) String detalle,
        Model model
) {
    try {
        emailService.enviarSolicitudCorreo(
                nombre, email, telefono, organizacion,
                deporte, tipoEvento, fecha, horario, lugar, detalle
        );
        model.addAttribute("enviado", true);
    } catch (Exception e) {
        e.printStackTrace();
        model.addAttribute("errorEnvio", "No se pudo enviar el correo. Revisa la configuración SMTP.");
    }
    return "solicitud";
}

}
