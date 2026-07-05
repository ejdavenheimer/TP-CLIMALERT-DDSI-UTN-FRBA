package ar.edu.utn.frba.ddsi.analisis.services.impl;

import ar.edu.utn.frba.ddsi.analisis.connectors.WeatherApiConnector;
import ar.edu.utn.frba.ddsi.analisis.models.clima.CondicionesClimaticas;
import ar.edu.utn.frba.ddsi.analisis.models.clima.RegistroHistorico;
import ar.edu.utn.frba.ddsi.analisis.repositories.RegistroHistoricoRepository;
import ar.edu.utn.frba.ddsi.analisis.services.ClimaService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ClimaServiceImpl implements ClimaService {

  private static final Logger log = LoggerFactory.getLogger(ClimaServiceImpl.class);

  private final WeatherApiConnector weatherApiConnector;
  private final RegistroHistoricoRepository registroHistoricoRepository;

  public ClimaServiceImpl(WeatherApiConnector weatherApiConnector,
                          RegistroHistoricoRepository registroHistoricoRepository) {
    this.weatherApiConnector = weatherApiConnector;
    this.registroHistoricoRepository = registroHistoricoRepository;
  }

  @Override
  public void consultarYRegistrar() {
    CondicionesClimaticas condiciones = weatherApiConnector.obtenerClimaActual();
    if (condiciones == null) {
      log.warn("WeatherAPI no devolvió datos; se omite el registro.");
      return;
    }

    registroHistoricoRepository.guardar(new RegistroHistorico(condiciones));
    log.info("[CONSULTA] Clima registrado -> {}", condiciones.resumen());
  }
}
