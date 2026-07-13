# gameshop4-rest

Proyecto Maven para IntelliJ IDEA que resuelve la Pregunta 1 del examen de Gestión de Servicios TICS.

## Requisitos

- JDK 22
- MySQL Server
- IntelliJ IDEA
- Base de datos `gameshop4`

## Configuración

Editar:

`src/main/resources/application.properties`

y colocar el usuario y contraseña de MySQL.

## Rutas

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/api/orders` | Lista todos los juegos |
| GET | `/api/orders/{id}` | Obtiene un juego |
| POST | `/api/orders` | Crea un juego |
| PUT | `/api/orders` | Actualiza un juego completo |

## Ejemplo POST

```json
{
  "nombre": "Minecraft",
  "precio": 99.90,
  "genero": {
    "idgenero": 1
  },
  "plataforma": {
    "idplataforma": 1
  },
  "editora": {
    "ideditora": 1
  },
  "distribuidora": {
    "iddistribuidora": 1
  }
}
```

## Ejemplo PUT

```json
{
  "idjuego": 1,
  "nombre": "Minecraft Deluxe",
  "precio": 119.90,
  "genero": {
    "idgenero": 1
  },
  "plataforma": {
    "idplataforma": 1
  },
  "editora": {
    "ideditora": 1
  },
  "distribuidora": {
    "iddistribuidora": 1
  }
}
```

> Si los nombres reales de las columnas de tu base de datos son distintos, ajusta las anotaciones `@Column` y `@JoinColumn`.
