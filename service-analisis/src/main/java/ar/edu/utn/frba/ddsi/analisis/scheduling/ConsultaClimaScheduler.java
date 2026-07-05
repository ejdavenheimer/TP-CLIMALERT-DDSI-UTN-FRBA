package ar.edu.utn.frba.ddsi.analisis.scheduling;

import ar.edu.utn.frba.ddsi.analisis.services.ClimaService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ConsultaClimaScheduler {

  private final ClimaService climaService;

  public ConsultaClimaScheduler(ClimaService climaService) {
    this.climaService = climaService;
  }

  // cada 5 min
  @Scheduled(fixedRateString = "${app.schedule.consulta-ms}")
  public void consultarClima() {
    climaService.consultarYRegistrar();
  }
}
