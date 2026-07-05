package ar.edu.utn.frba.ddsi.analisis.scheduling;

import ar.edu.utn.frba.ddsi.analisis.services.AnalisisService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class AnalisisScheduler {

  private final AnalisisService analisisService;

  public AnalisisScheduler(AnalisisService analisisService) {
    this.analisisService = analisisService;
  }

  // cada 1 min
  @Scheduled(fixedRateString = "${app.schedule.analisis-ms}")
  public void analizar() {
    analisisService.analizarUltimo();
  }
}
