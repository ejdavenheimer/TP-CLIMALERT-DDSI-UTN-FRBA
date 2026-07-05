package ar.edu.utn.frba.ddsi.notificacion.services.impl;

import ar.edu.utn.frba.ddsi.notificacion.models.notificacion.TipoNotificacion;
import ar.edu.utn.frba.ddsi.notificacion.services.CreadorDeMensaje;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class CreadorDeMensajeImpl implements CreadorDeMensaje {

  private final Map<TipoNotificacion, String> plantillas = Map.of(
      TipoNotificacion.ALERTA_CLIMATICA,
      """
      ⚠ ALERTA CLIMÁTICA en {ubicacion}

      Se detectaron condiciones climáticas peligrosas:
        • Temperatura: {temperatura} °C
        • Humedad: {humedad} %
        • Condición: {condicion}
        • Fecha de medición: {fecha}

      Aviso automático generado por Climalert.
      """
  );

  @Override
  public String crear(TipoNotificacion tipo, Map<String, String> datos) {
    String plantilla = plantillas.get(tipo);
    if (plantilla == null) {
      throw new IllegalArgumentException("No hay plantilla definida para el tipo: " + tipo);
    }
    String mensaje = plantilla;
    for (Map.Entry<String, String> dato : datos.entrySet()) {
      mensaje = mensaje.replace("{" + dato.getKey() + "}", dato.getValue());
    }
    return mensaje;
  }
}
