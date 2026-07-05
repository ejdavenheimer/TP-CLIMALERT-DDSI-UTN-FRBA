package ar.edu.utn.frba.ddsi.analisis.services.impl;

import ar.edu.utn.frba.ddsi.analisis.dto.AlertaEvento;
import ar.edu.utn.frba.ddsi.analisis.messaging.AlertaPublisher;
import ar.edu.utn.frba.ddsi.analisis.models.clima.CondicionesClimaticas;
import ar.edu.utn.frba.ddsi.analisis.models.clima.CriterioDeAlerta;
import ar.edu.utn.frba.ddsi.analisis.models.clima.RegistroHistorico;
import ar.edu.utn.frba.ddsi.analisis.repositories.RegistroHistoricoRepository;
import ar.edu.utn.frba.ddsi.analisis.services.AnalisisService;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AnalisisServiceImpl implements AnalisisService {

  private static final Logger log = LoggerFactory.getLogger(AnalisisServiceImpl.class);

  private final RegistroHistoricoRepository registroHistoricoRepository;
  private final CriterioDeAlerta criterioDeAlerta;
  private final AlertaPublisher alertaPublisher;

  public AnalisisServiceImpl(RegistroHistoricoRepository registroHistoricoRepository,
                             CriterioDeAlerta criterioDeAlerta,
                             AlertaPublisher alertaPublisher) {
    this.registroHistoricoRepository = registroHistoricoRepository;
    this.criterioDeAlerta = criterioDeAlerta;
    this.alertaPublisher = alertaPublisher;
  }

  @Override
  public void analizarUltimo() {
    Optional<RegistroHistorico> ultimo = registroHistoricoRepository.buscarUltimo();
    if (ultimo.isEmpty()) {
      log.info("Todavía no hay mediciones para analizar.");
      return;
    }

    CondicionesClimaticas condiciones = ultimo.get().getCondiciones();
    if (!criterioDeAlerta.esCritica(condiciones)) {
      log.info("[ANALISIS] Última medición: {} -> dentro de parámetros normales, sin alerta.",
          condiciones.resumen());
      return;
    }

    log.warn("[ANALISIS] Última medición: {} -> ¡CONDICIONES CRÍTICAS! Publicando alerta.",
        condiciones.resumen());
    alertaPublisher.publicar(aEvento(condiciones));
  }

  private AlertaEvento aEvento(CondicionesClimaticas c) {
    return new AlertaEvento(
        c.getUbicacion(),
        c.getTemperatura(),
        c.getHumedad(),
        c.getCondicion(),
        c.getFechaMedicion());
  }
}
