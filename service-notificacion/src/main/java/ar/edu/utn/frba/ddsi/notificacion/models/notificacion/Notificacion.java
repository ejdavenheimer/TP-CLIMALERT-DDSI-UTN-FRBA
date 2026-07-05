package ar.edu.utn.frba.ddsi.notificacion.models.notificacion;

import ar.edu.utn.frba.ddsi.notificacion.models.contacto.MedioDeContacto;
import java.time.LocalDateTime;
import lombok.Getter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Getter
public class Notificacion {

  private static final Logger log = LoggerFactory.getLogger(Notificacion.class);
  private static final int MAX_INTENTOS = 3;

  private final TipoNotificacion tipo;
  private final MedioDeContacto medioDeContacto;
  private final String mensaje;
  private final String nombreDestinatario;
  private final LocalDateTime fechaCreacion;

  private EstadoNotificacion estado;
  private int intentos;
  private LocalDateTime fechaEnvio;

  public Notificacion(TipoNotificacion tipo, MedioDeContacto medioDeContacto,
                      String mensaje, String nombreDestinatario) {
    this.tipo = tipo;
    this.medioDeContacto = medioDeContacto;
    this.mensaje = mensaje;
    this.nombreDestinatario = nombreDestinatario;
    this.estado = EstadoNotificacion.PENDIENTE;
    this.intentos = 0;
    this.fechaCreacion = LocalDateTime.now();
  }

  public void notificar() {
    try {
      medioDeContacto.enviar(mensaje);
      marcarComoEnviado();
    } catch (Exception e) {
      registrarIntentoFallido();
      log.error("Falló el envío a {} (intento {}/{}): {}",
          nombreDestinatario, intentos, MAX_INTENTOS, e.getMessage());
    }
  }

  public void marcarComoEnviado() {
    this.estado = EstadoNotificacion.ENVIADA;
    this.fechaEnvio = LocalDateTime.now();
  }

  public void registrarIntentoFallido() {
    this.intentos++;
    // agotados los reintentos -> FALLIDA; si no, sigue PENDIENTE para reintentar
    this.estado = (intentos >= MAX_INTENTOS)
        ? EstadoNotificacion.FALLIDA
        : EstadoNotificacion.PENDIENTE;
  }

  public boolean estaPendiente() {
    return estado == EstadoNotificacion.PENDIENTE;
  }

  public boolean fueEnviada() {
    return estado == EstadoNotificacion.ENVIADA;
  }
}
