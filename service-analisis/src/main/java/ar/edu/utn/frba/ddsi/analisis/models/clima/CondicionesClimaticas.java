package ar.edu.utn.frba.ddsi.analisis.models.clima;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CondicionesClimaticas {

  private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM HH:mm");

  private final String ubicacion;
  private final double temperatura;   // °C
  private final double humedad;       // %
  private final String condicion;
  private final LocalDateTime fechaMedicion;

  public String resumen() {
    return String.format("%s | %.1f°C | %.0f%% humedad | %s | %s",
        ubicacion, temperatura, humedad, condicion, fechaMedicion.format(FMT));
  }
}
