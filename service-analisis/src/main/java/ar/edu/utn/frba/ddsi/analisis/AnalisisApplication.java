package ar.edu.utn.frba.ddsi.analisis;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.client.RestClient;

@SpringBootApplication
@EnableScheduling
public class AnalisisApplication {

  public static void main(String[] args) {
    SpringApplication.run(AnalisisApplication.class, args);
  }

  @Bean
  public RestClient weatherRestClient(@Value("${app.weather.base-url}") String baseUrl) {
    return RestClient.builder()
        .baseUrl(baseUrl)
        .build();
  }
}
