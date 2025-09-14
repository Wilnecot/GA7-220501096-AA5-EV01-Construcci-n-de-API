# DOCUMENTACION DEL SERVICIO — EV01

## Endpoints
- **POST /api/auth/register** — Registra usuario (JSON: username, password).
  - 200 OK: {"success": true, "message": "Registro exitoso para: ..."}  
  - 400 Bad Request si el usuario existe.

- **POST /api/auth/login** — Autentica usuario (JSON: username, password).
  - 200 OK: {"success": true, "message": "Autenticación satisfactoria."}
  - 401 Unauthorized: {"success": false, "message": "Error en la autenticación."}

## Notas
- La contraseña se guarda **en hash BCrypt** (no texto plano).
- BD **H2 en memoria** para pruebas rápidas.
- Código con **comentarios** y organizado por capas (controller/service/repository/model).
