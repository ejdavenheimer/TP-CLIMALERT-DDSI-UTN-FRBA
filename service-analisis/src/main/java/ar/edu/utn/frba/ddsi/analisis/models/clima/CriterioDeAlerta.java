package ar.edu.utn.frba.ddsi.analisis.models.clima;

import org.springframework.stereotype.Component;

@Component
public class CriterioDeAlerta {

  private static final double TEMPERATURA_CRITICA = 35.0;
  private static final double HUMEDAD_CRITICA = 60.0;

  public boolean esCritica(CondicionesClimaticas condiciones) {
    return condiciones.getTemperatura() > TEMPERATURA_CRITICA
        && condiciones.getHumedad() > HUMEDAD_CRITICA;
  }
}
