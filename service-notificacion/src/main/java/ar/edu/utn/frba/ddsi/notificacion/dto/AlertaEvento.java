package ar.edu.utn.frba.ddsi.notificacion.dto;

import java.time.LocalDateTime;

public record AlertaEvento(
    String ubicacion,
    double temperatura,
    double humedad,
    String condicion,
    LocalDateTime fechaMedicion
) {}
