# Climalert

Sistema de **monitoreo climático y envío automático de alertas**. Es un servicio
autónomo (sin interfaz gráfica) que cada cierto tiempo consulta el clima a WeatherAPI (proveedor externo), lo analiza y, cuando detecta condiciones peligrosas, avisa por
correo a las entidades correspondientes.

Las **alerta** se dan a partir de **temperatura > 35° Y humedad > 60%**.

---

## Flujo

1. **Consulta el clima** a [WeatherAPI](https://www.weatherapi.com/) (endpoint
   `/current.json`) para una ubicación fija (CABA) **cada 5 minutos**, y guarda cada
   medición en un registro histórico local.
2. **Analiza la última medición cada 1 minuto**. Si la temperatura y la humedad
   superan los umbrales, genera una **alerta**.
3. **Notifica por correo** a `admin@clima.com`, `emergencias@clima.com` y
   `meteorologia@clima.com`, con el detalle completo del clima.

Son dos servicios: **service-analisis** detecta las alertas y **service-notificacion**
manda los mails. Se comunican por **RabbitMQ**.

---

## Cómo correrlo

Necesitás **Docker Desktop**, **Java 21** e **IntelliJ IDEA**.

**1. Levantar RabbitMQ y Mailpit** (con Docker Desktop abierto), parado en la raíz:

```bash
docker compose up -d rabbitmq mailpit
```

**2. Correr los dos servicios** desde IntelliJ: `AnalisisApplication` y `NotificacionApplication`.

**3. Ver los mails** en Mailpit → http://localhost:8025
(y el broker en http://localhost:15672, usuario `guest`, pass `guest`).

> Con los umbrales reales (>35° y >60%) casi nunca salta. Para probar en el momento,
> bajá `TEMPERATURA_CRITICA` en `CondicionesClimaticas.java` y reiniciá `AnalisisApplication`.
