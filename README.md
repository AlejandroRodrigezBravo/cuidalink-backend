# CuidaLink Backend

Plataforma de gestión y contratación de cuidadores verificados para personas mayores.

## Stack técnico

- Java 21 + Spring Boot 3.3
- Spring Security + JWT
- MySQL 8 + Flyway
- MapStruct + Lombok
- OpenAPI / Swagger UI
- Docker + Docker Compose

## Requisitos

- JDK 21+
- Maven 3.9+
- Docker y Docker Compose
- MySQL 8 (o usar docker-compose)

## Arrancar en desarrollo

```bash
# 1. Levantar MySQL con Docker
docker-compose up -d mysql

# 2. Ejecutar la aplicación
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

## Arrancar todo con Docker

```bash
docker-compose up --build
```

## Acceder a Swagger UI

```
http://localhost:8080/swagger-ui.html
```

## Estructura del proyecto

```
src/main/java/com/cuidalink/
├── config/          # Configuración Spring (CORS, OpenAPI, Web)
├── security/        # JWT, filtros, UserDetails
├── auth/            # Autenticación (login, registro)
├── user/            # Gestión de usuarios
├── caregiver/       # Perfil y búsqueda de cuidadores
├── carerecipient/   # Personas mayores (care recipients)
├── booking/         # Contratación de servicios + matching
├── checkin/         # Check-in diario del cuidador
├── review/          # Valoraciones
├── notification/    # Notificaciones
├── admin/           # Panel de administración
└── shared/          # Excepciones, DTOs comunes, utilidades
```

## Perfiles

- `dev` → H2 / MySQL local, logs DEBUG
- `prod` → MySQL producción, logs WARN
