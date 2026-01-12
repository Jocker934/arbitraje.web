package com.arbitraje.deportivo.arbitraje_web.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    // Cambia este correo por el que debe recibir las solicitudes
    private static final String DESTINO = "arbitrosrubenlozano24@gmail.com";

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void enviarSolicitudCorreo(String nombre,
                                      String email,
                                      String telefono,
                                      String organizacion,
                                      String deporte,
                                      String tipoEvento,
                                      String fecha,
                                      String horario,
                                      String lugar,
                                      String detalle) {

        String asunto = "Nueva solicitud de arbitraje - " + nombre;

        StringBuilder cuerpo = new StringBuilder();
        cuerpo.append("Se ha recibido una nueva solicitud de servicio de arbitraje.\n\n")
                .append("Nombre: ").append(nombre).append("\n")
                .append("Correo: ").append(email).append("\n")
                .append("Teléfono: ").append(telefono).append("\n")
                .append("Organización: ").append(organizacion).append("\n")
                .append("Deporte: ").append(deporte).append("\n")
                .append("Tipo de evento: ").append(tipoEvento).append("\n")
                .append("Fecha tentativa: ").append(fecha).append("\n")
                .append("Horarios: ").append(horario).append("\n")
                .append("Lugar: ").append(lugar).append("\n\n")
                .append("Detalle adicional:\n")
                .append(detalle == null ? "" : detalle)
                .append("\n");

        try {
            SimpleMailMessage mensaje = new SimpleMailMessage();
            mensaje.setTo(DESTINO);
            mensaje.setSubject(asunto);
            mensaje.setText(cuerpo.toString());
            mensaje.setReplyTo(email);

            mailSender.send(mensaje);
            System.out.println("✅ Correo de solicitud enviado correctamente.");
        } catch (Exception e) {
            // No reventamos la app, solo logueamos el error
            System.err.println("❌ Error al enviar el correo de solicitud: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
