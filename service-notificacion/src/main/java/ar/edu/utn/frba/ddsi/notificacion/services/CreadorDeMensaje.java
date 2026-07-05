package ar.edu.utn.frba.ddsi.notificacion.services;

import ar.edu.utn.frba.ddsi.notificacion.models.notificacion.TipoNotificacion;
import java.util.Map;

public interface CreadorDeMensaje {

  String crear(TipoNotificacion tipo, Map<String, String> datos);
}
