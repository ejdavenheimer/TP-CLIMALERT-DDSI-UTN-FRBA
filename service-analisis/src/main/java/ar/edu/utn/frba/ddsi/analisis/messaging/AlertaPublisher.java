package ar.edu.utn.frba.ddsi.analisis.messaging;

import ar.edu.utn.frba.ddsi.analisis.dto.AlertaEvento;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AlertaPublisher {

  private static final Logger log = LoggerFactory.getLogger(AlertaPublisher.class);

  private final RabbitTemplate rabbitTemplate;
  private final String exchange;
  private final String routingKey;

  public AlertaPublisher(
      RabbitTemplate rabbitTemplate,
      @Value("${app.alertas.exchange}") String exchange,
      @Value("${app.alertas.routing-key}") String routingKey) {
    this.rabbitTemplate = rabbitTemplate;
    this.exchange = exchange;
    this.routingKey = routingKey;
  }

  public void publicar(AlertaEvento evento) {
    try {
      rabbitTemplate.convertAndSend(exchange, routingKey, evento);
      log.info("Alerta publicada en '{}' (routing key '{}') para {}: {}°C, {}% humedad",
          exchange, routingKey, evento.ubicacion(), evento.temperatura(), evento.humedad());
    } catch (AmqpException e) {
      log.error("No se pudo publicar la alerta: {}", e.getMessage());
    }
  }
}
