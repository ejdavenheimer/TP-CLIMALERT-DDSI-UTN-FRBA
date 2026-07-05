package ar.edu.utn.frba.ddsi.notificacion.messaging;

import ar.edu.utn.frba.ddsi.notificacion.connectors.CorreoConnector;
import ar.edu.utn.frba.ddsi.notificacion.dto.AlertaEvento;
import ar.edu.utn.frba.ddsi.notificacion.models.contacto.Correo;
import ar.edu.utn.frba.ddsi.notificacion.models.notificacion.Notificacion;
import ar.edu.utn.frba.ddsi.notificacion.models.notificacion.TipoNotificacion;
import ar.edu.utn.frba.ddsi.notificacion.services.CreadorDeMensaje;
import ar.edu.utn.frba.ddsi.notificacion.services.GestorDeNotificaciones;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AlertaListener {

  private static final Logger log = LoggerFactory.getLogger(AlertaListener.class);
  private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

  private final GestorDeNotificaciones gestor;
  private final CreadorDeMensaje creadorDeMensaje;
  private final CorreoConnector correoConnector;
  private final List<String> destinatarios;

  public AlertaListener(GestorDeNotificaciones gestor,
                        CreadorDeMensaje creadorDeMensaje,
                        CorreoConnector correoConnector,
                        @Value("${app.notificaciones.destinatarios}") List<String> destinatarios) {
    this.gestor = gestor;
    this.creadorDeMensaje = creadorDeMensaje;
    this.correoConnector = correoConnector;
    this.destinatarios = destinatarios;
  }

  @RabbitListener(queues = "${app.alertas.queue}")
  public void onAlerta(AlertaEvento alerta) {
    log.info("Alerta recibida de la cola: {}°C, {}% humedad en {}",
        alerta.temperatura(), alerta.humedad(), alerta.ubicacion());

    String mensaje = creadorDeMensaje.crear(TipoNotificacion.ALERTA_CLIMATICA, datosDe(alerta));

    // 1 alerta => 1 Notificacion por destinatario
    for (String email : destinatarios) {
      Correo correo = new Correo(correoConnector, email);
      gestor.encolar(new Notificacion(TipoNotificacion.ALERTA_CLIMATICA, correo, mensaje, email));
    }

    // intento inmediato; lo que falle queda pendiente para el scheduler
    gestor.procesarPendientes();
  }

  private Map<String, String> datosDe(AlertaEvento alerta) {
    return Map.of(
        "ubicacion", alerta.ubicacion(),
        "temperatura", String.valueOf(alerta.temperatura()),
        "humedad", String.valueOf(alerta.humedad()),
        "condicion", alerta.condicion() != null ? alerta.condicion() : "",
        "fecha", alerta.fechaMedicion() != null ? alerta.fechaMedicion().format(FMT) : "");
  }
}
