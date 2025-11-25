# Proyecto - CRUD de Estudiantes (Spring Boot + SQLite)

## Resumen
Proyecto académico que implementa un servicio REST para gestionar estudiantes (CRUD),
con validaciones, manejo de excepciones, pruebas unitarias y generación de certificado PDF.

## Requisitos
- Java 17+
- Maven

## Ejecutar
1. Clona el repo (o descomprime el zip).
2. Ejecuta:
```bash
mvn clean install
mvn spring-boot:run
```
La aplicación correrá en `http://localhost:8080`.

## Endpoints
- `POST /api/students` - Crear estudiante
- `GET /api/students` - Listar estudiantes
- `GET /api/students/{id}` - Obtener por id
- `PUT /api/students/{id}` - Actualizar
- `DELETE /api/students/{id}` - Eliminar
- `POST /api/students/{id}/certificate` - (BONUS) Generar certificado PDF

## Ejemplo curl - Crear
```bash
curl -X POST http://localhost:8080/api/students \
 -H "Content-Type: application/json" \
 -d '{"firstName":"Ana","lastName":"Gomez","email":"ana.gomez@email.com","dateOfBirth":"2003-05-12","program":"Ingenieria de Sistemas","documentNumber":"123456789"}'
```

## Tests
Ejecuta `mvn test`.

## SQLite
El archivo `students.db` se generará en la raíz del proyecto al iniciar la aplicación.
Puedes abrirlo con DB Browser for SQLite.

# proyectofinalstudents
