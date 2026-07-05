package ar.edu.utn.frba.ddsi.analisis.models.clima;

import java.time.LocalDateTime;
import lombok.Getter;

@Getter
public class RegistroHistorico {

  private final CondicionesClimaticas condiciones;
  private final LocalDateTime fechaRegistro;

  public RegistroHistorico(CondicionesClimaticas condiciones) {
    this.condiciones = condiciones;
    this.fechaRegistro = LocalDateTime.now();
  }
}
