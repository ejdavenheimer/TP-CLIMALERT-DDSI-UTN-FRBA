package ar.edu.utn.frba.ddsi.analisis.connectors;

import ar.edu.utn.frba.ddsi.analisis.connectors.dto.WeatherResponse;
import ar.edu.utn.frba.ddsi.analisis.models.clima.CondicionesClimaticas;
import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class WeatherApiConnector {

  private static final Logger log = LoggerFactory.getLogger(WeatherApiConnector.class);

  private final RestClient restClient;
  private final String apiKey;
  private final String location;

  public WeatherApiConnector(
      RestClient weatherRestClient,
      @Value("${app.weather.api-key}") String apiKey,
      @Value("${app.weather.location}") String location) {
    this.restClient = weatherRestClient;
    this.apiKey = apiKey;
    this.location = location;
  }

  // busca el clima en WeatherAPI y lo devuelve ya como dominio (null si no trajo datos)
  public CondicionesClimaticas obtenerClimaActual() {
    log.info("Consultando WeatherAPI /current.json para '{}'", location);
    WeatherResponse respuesta = restClient.get()
        .uri(uriBuilder -> uriBuilder
            .path("/current.json")
            .queryParam("key", apiKey)
            .queryParam("q", location)
            .queryParam("aqi", "no")
            .build())
        .retrieve()
        .body(WeatherResponse.class);
    return mapear(respuesta);
  }

  private CondicionesClimaticas mapear(WeatherResponse respuesta) {
    if (respuesta == null || respuesta.current() == null) {
      return null;
    }
    String ubicacion = respuesta.location() != null ? respuesta.location().name() : "desconocida";
    String condicion = respuesta.current().condition() != null
        ? respuesta.current().condition().text()
        : "";
    return new CondicionesClimaticas(
        ubicacion,
        respuesta.current().temperaturaC(),
        respuesta.current().humidity(),
        condicion,
        LocalDateTime.now());
  }
}
