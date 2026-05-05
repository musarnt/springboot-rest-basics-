# springboot-rest-basics

REST API built with Spring Boot | Controller → Service → Repository pattern | In-memory CRUD for Coders 🚀

## Stack

- Java 17
- Spring Boot 3
- Lombok
- Thymeleaf

## Estructura del proyecto

```
src/main/java/com/riwi/demo/
├── controllers/
│   ├── CoderController.java       # Endpoints REST
│   ├── CoderViewController.java   # Vistas Thymeleaf
│   └── GlobalExceptionHandler.java
├── models/
│   └── Coder.java
├── repositories/
│   ├── ICoderRepository.java
│   └── CoderRepository.java
└── services/
    └── CoderService.java
```

## Endpoints

| Método | Ruta | Descripción |
|--------|------|-------------|
| GET | `/api/coders` | Obtener todos los coders |
| GET | `/api/coders/{id}` | Obtener coder por ID |
| GET | `/api/coders/search?clan=` | Filtrar por clan |
| POST | `/api/coders` | Crear un coder |
| PUT | `/api/coders/{id}` | Actualizar un coder |
| DELETE | `/api/coders/{id}` | Eliminar un coder |

## Vistas

| Ruta | Descripción |
|------|-------------|
| `/coders/view` | Lista de todos los coders |
| `/coders/view/{id}` | Detalle de un coder |

## Ejecutar el proyecto

```bash
./mvnw spring-boot:run
```

La app corre en `http://localhost:8080`

## Ejemplo de request

```json
POST /api/coders
Content-Type: application/json

{
  "id": "1",
  "name": "Juan",
  "clan": "Java"
}
```

## TO-DO

- [ ] Conectar base de datos real (PostgreSQL)
- [ ] Mejorar vistas con CSS / Bootstrap
- [ ] Implementar DTOs
- [ ] Manejo de excepciones más robusto
