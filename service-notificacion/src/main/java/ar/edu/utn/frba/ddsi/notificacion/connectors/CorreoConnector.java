package ar.edu.utn.frba.ddsi.notificacion.connectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class CorreoConnector {

  private static final Logger log = LoggerFactory.getLogger(CorreoConnector.class);

  private final JavaMailSender mailSender;
  private final String remitente;

  public CorreoConnector(JavaMailSender mailSender,
                         @Value("${app.notificaciones.remitente}") String remitente) {
    this.mailSender = mailSender;
    this.remitente = remitente;
  }

  public void enviarMensaje(String destino, String asunto, String cuerpo) {
    SimpleMailMessage mail = new SimpleMailMessage();
    mail.setFrom(remitente);
    mail.setTo(destino);
    mail.setSubject(asunto);
    mail.setText(cuerpo);
    mailSender.send(mail);
    log.info("Correo enviado a {}", destino);
  }
}
