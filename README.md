# Trabajo Practico
Trabajo práctico de la Unidad 1 de Metodología de Sistemas II (TUP — UTN San Nicolás).
Sistema de gestión de turnos médicos del Hospital Central.

## Entregas

Cada parte del trabajo práctico está tageada.

| Tag | Contenido |
|---|---|
| `estado-inicial` | Código base entregado por la cátedra, sin modificar |
| `estado-final-parte1` | Parte 1 — Calidad de diseño y construcción |
| `estado-inicial-parte2` | Clase `Notificador` agregada, sin modificar |
| `estado-parte2-b` | Parte 2B — Interfaz `Notificacion` y sus implementaciones |
| `estado-parte2-c` | Parte 2C — Extensibilidad: Telegram y Push |
| `estado-final-parte2` | Parte 2D — Inversión de dependencias con `GestorTurnos` |
| `estado-inicial-parte3` | Clase `Facturacion` agregada, sin modificar |
| `estado-final-parte3` | Parte 3 — Clean Code y code review |

Para ver qué cambió en cada parte:

```bash
git diff --stat estado-inicial estado-final-parte1
git diff --stat estado-parte2-b estado-parte2-c
```

## Estructura

```
proyectometodologia2/
└── metodologia2/
    ├── pom.xml
    └── src/main/java/tup/maxipetrei/
        ├── Main.java
        │
        ├── TurnoManager.java            <- parte 1
        ├── SolicitudTurno.java
        ├── Turno.java
        ├── TipoCobertura.java
        │
        ├── AgendaTurnos.java            <- parte 2
        ├── GestorTurnos.java
        ├── Notificacion.java
        ├── EmailNotificacion.java
        ├── SmsNotificacion.java
        ├── WhatsappNotificacion.java
        ├── TelegramNotificacion.java
        ├── PushNotificacion.java
        │
        ├── Facturacion.java             <- parte 3
        └── SolicitudFacturacion.java
```

## Requisitos

- JDK 21
- Maven 3.9+
