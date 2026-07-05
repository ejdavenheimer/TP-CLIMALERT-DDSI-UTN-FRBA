package ar.edu.utn.frba.ddsi.notificacion.services.impl;

import ar.edu.utn.frba.ddsi.notificacion.models.notificacion.Notificacion;
import ar.edu.utn.frba.ddsi.notificacion.services.GestorDeNotificaciones;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class GestorDeNotificacionesImpl implements GestorDeNotificaciones {

  private static final Logger log = LoggerFactory.getLogger(GestorDeNotificacionesImpl.class);

  private final List<Notificacion> notificaciones = new CopyOnWriteArrayList<>();

  @Override
  public void encolar(Notificacion notificacion) {
    notificaciones.add(notificacion);
    log.info("Notificación encolada para {} (estado {})",
        notificacion.getNombreDestinatario(), notificacion.getEstado());
  }

  @Override
  public void procesarPendientes() {
    List<Notificacion> pendientes = obtenerPendientes();
    if (pendientes.isEmpty()) {
      return;
    }
    log.info("Procesando {} notificación(es) pendiente(s)...", pendientes.size());
    pendientes.forEach(Notificacion::notificar);
  }

  @Override
  public List<Notificacion> obtenerPendientes() {
    return notificaciones.stream().filter(Notificacion::estaPendiente).toList();
  }

  @Override
  public List<Notificacion> obtenerEnviadas() {
    return notificaciones.stream().filter(Notificacion::fueEnviada).toList();
  }
}
