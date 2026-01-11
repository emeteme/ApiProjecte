package com.marc.apiproyecto.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Value("${app.name:Fitness Tracker}")
    private String appName;

    /**
     * Envía un email de bienvenida al usuario registrado
     */
    public void enviarEmailBienvenida(String toEmail, String nombreUsuario, String contrasenya) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("¡Bienvenido a " + appName + "!");

            String body = construirMensajeBienvenida(nombreUsuario, toEmail, contrasenya);
            message.setText(body);

            mailSender.send(message);

            System.out.println("Email de bienvenida enviado a: " + toEmail);
        } catch (Exception e) {
            System.err.println("Error enviando email a " + toEmail + ": " + e.getMessage());
            throw new RuntimeException("Error enviando email", e);
        }
    }

    /**
     * Construye el mensaje de bienvenida
     */
    private String construirMensajeBienvenida(String nombre, String correo, String contrasenya) {

        String mensaje = "¡Hola " + nombre + "!\n\n" +
                "Gracias por registrarte en " + appName + ".\n\n" +
                "Tus credenciales de acceso son:\n" +
                "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n" +
                "📧 Correo: " + correo + "\n" +
                "🔐 Contraseña: " + contrasenya + "\n" +
                "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n" +
                "Con " + appName + " podrás:\n" +
                "✅ Crear rutinas de entrenamiento personalizadas\n" +
                "✅ Registrar tus entrenamientos diarios\n" +
                "✅ Seguir tu progreso con estadísticas detalladas\n" +
                "✅ Establecer y superar tus récords personales\n\n" +
                "¡Empieza a entrenar y alcanza tus objetivos! 💪\n\n" +
                "Si tienes alguna pregunta, no dudes en contactarnos.\n\n" +
                "Saludos,\n" +
                "El equipo de " + appName;

        return mensaje;
    }

    /**
     * Envía un email genérico
     */
    public void enviarEmail(String toEmail, String subject, String body) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject(subject);
            message.setText(body);

            mailSender.send(message);

            System.out.println("Email enviado a: " + toEmail);
        } catch (Exception e) {
            System.err.println("Error enviando email: " + e.getMessage());
            throw new RuntimeException("Error enviando email", e);
        }
    }
}