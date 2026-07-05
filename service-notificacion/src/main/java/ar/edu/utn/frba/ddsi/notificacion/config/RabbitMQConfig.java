package ar.edu.utn.frba.ddsi.notificacion.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableRabbit
public class RabbitMQConfig {

  @Value("${app.alertas.exchange}")
  private String exchangeName;

  @Bean
  public TopicExchange alertasExchange() {
    return new TopicExchange(exchangeName, true, false);
  }

  @Bean
  public Queue alertasQueue(@Value("${app.alertas.queue}") String name) {
    return QueueBuilder.durable(name).build();
  }

  @Bean
  public Binding alertasBinding(Queue alertasQueue, TopicExchange alertasExchange,
                                @Value("${app.alertas.routing-key}") String routingKey) {
    return BindingBuilder.bind(alertasQueue).to(alertasExchange).with(routingKey);
  }

  @Bean
  public MessageConverter jsonMessageConverter() {
    return new JacksonJsonMessageConverter();
  }
}
