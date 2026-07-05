package ar.edu.utn.frba.ddsi.notificacion.models.contacto;

import ar.edu.utn.frba.ddsi.notificacion.connectors.CorreoConnector;

public class Correo implements MedioDeContacto {

  private static final String ASUNTO = "⚠ Alerta climática - Climalert";

  private final CorreoConnector connector;
  private final String email;

  public Correo(CorreoConnector connector, String email) {
    this.connector = connector;
    this.email = email;
  }

  @Override
  public void enviar(String mensaje) {
    connector.enviarMensaje(email, ASUNTO, mensaje);
  }
}
