package ar.edu.utn.frba.ddsi.notificacion.scheduling;

import ar.edu.utn.frba.ddsi.notificacion.services.GestorDeNotificaciones;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class NotificacionScheduler {

  private final GestorDeNotificaciones gestor;

  public NotificacionScheduler(GestorDeNotificaciones gestor) {
    this.gestor = gestor;
  }

  // reintenta las que quedaron pendientes (ej. SMTP caído)
  @Scheduled(fixedRateString = "${app.notificaciones.reintento-ms}")
  public void reintentarPendientes() {
    gestor.procesarPendientes();
  }
}
