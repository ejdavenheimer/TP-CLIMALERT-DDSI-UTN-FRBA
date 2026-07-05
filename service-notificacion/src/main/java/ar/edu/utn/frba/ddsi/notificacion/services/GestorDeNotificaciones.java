package ar.edu.utn.frba.ddsi.notificacion.services;

import ar.edu.utn.frba.ddsi.notificacion.models.notificacion.Notificacion;
import java.util.List;

public interface GestorDeNotificaciones {

  void encolar(Notificacion notificacion);

  void procesarPendientes();

  List<Notificacion> obtenerPendientes();

  List<Notificacion> obtenerEnviadas();
}
