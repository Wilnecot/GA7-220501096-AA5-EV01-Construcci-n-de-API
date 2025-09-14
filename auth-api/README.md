# Auth API — GA7-220501096-AA5-EV01

Servicio web de **registro** y **inicio de sesión** con Spring Boot 3, H2 y BCrypt.

## Ejecutar
```bash
mvn spring-boot:run
```
- Swagger: http://localhost:8080/swagger-ui.html

## Probar con cURL
```bash
# Registro
curl -X POST http://localhost:8080/api/auth/register -H "Content-Type: application/json" -d "{"username":"wilmer","password":"123456"}"

# Login OK
curl -X POST http://localhost:8080/api/auth/login -H "Content-Type: application/json" -d "{"username":"wilmer","password":"123456"}"

# Login FALLO
curl -X POST http://localhost:8080/api/auth/login -H "Content-Type: application/json" -d "{"username":"wilmer","password":"wrong"}"
```
