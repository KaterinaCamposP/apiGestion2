# Ejemplos de peticiones (con sofia / Academy)

Este documento contiene ejemplos prácticos para autenticar y consumir la API.

Notas rápidas

- Base URL: http://localhost:8080
- Content-Type: application/json
- Autenticación: JWT en header Authorization: Bearer <accessToken>

## 1) Registro de Admin

POST /api/auth/register

Body

```json
{
  "username": "sofia",
  "password": "Academy"
}
```

Respuestas

- 200 OK: usuario creado
- 404 Not Found: el registro está deshabilitado (security.auth.registration-enabled: false)
- 400 Bad Request: username ya existe o validación

## 1) Registro de Usuario

POST /api/v1/usuarios

Body

```json
{
  "nombre": "Sofía",
  "apellido": "Academy",
  "rut": "12.345.678-9",
  "correo": "sofia@example.com",
  "password": "Academy123",
}
```
## 1.2) Obtener Usuario

GET /api/v1/usuarios

Respuesta 200
```json
[
    {
        "id": 1,
        "nombre": "Carolina",
        "apellido": "Academy",
        "rut": "12.345.678-9",
        "correo": "carolina@example.com",
        "password": "Academy123",
        "active": false
    }
]
```

Respuestas

- 201 Created: usuario creado correctamente
- 400 Bad Request: validación fallida
- 409 Conflict: correo ya registrado

## 2) Login (obtener tokens)

POST /api/auth/login

Body

```json
{
  "username": "sofia",
  "password": "Academy"
}
```

Respuesta 200

```json
{
  "accessToken": "<jwt>",
  "expiresIn": 900,
  "refreshToken": "<jwt>"
}
```

Errores comunes

- 401 Unauthorized: credenciales inválidas

## 3) Refresh (renovar tokens)

POST /api/auth/refresh

Header

```
Content-Type: text/plain
```

Body (texto plano)

```
<refresh-jwt>
```

Respuesta 200

```json
{
  "accessToken": "<nuevo-access-jwt>",
  "expiresIn": 900,
  "refreshToken": "<nuevo-refresh-jwt>"
}
```

## 4) Crear un producto (ADMIN requerido)

POST /api/v1/productos

Headers

```
Authorization: Bearer <access-jwt>
Content-Type: application/json
```

Body

```json
{
  "nombre": "Laptop Lenovo",
  "descripcion": "ThinkPad X1 Carbon Gen 10",
  "precio": 1299000,
  "stock": 15
}
```

Respuesta 201

```json
{
  "id": 1,
  "nombre": "Laptop Lenovo",
  "descripcion": "ThinkPad X1 Carbon Gen 10",
  "precio": 1299000,
  "stock": 15
}
```

## 5) Listar productos (USER o ADMIN)

GET /api/v1/productos

Headers

```
Authorization: Bearer <access-jwt>
```

Respuesta 200

```json
[
  {
    "id": 1,
    "nombre": "Laptop Lenovo",
    "descripcion": "ThinkPad X1 Carbon Gen 10",
    "precio": 1299000,
    "stock": 15
  }
]
```

## 6) Actualizar producto (ADMIN)

PUT /api/v1/productos/1

Headers

```
Authorization: Bearer <access-jwt>
Content-Type: application/json
```

Body

```json
{
  "nombre": "Laptop Lenovo Actualizada",
  "descripcion": "ThinkPad X1 Carbon Gen 11",
  "precio": 1399000,
  "stock": 20,
  "active": true
}
```

Respuesta 200

```json
{
  "id": 1,
  "nombre": "Laptop Lenovo Actualizada",
  "descripcion": "ThinkPad X1 Carbon Gen 11",
  "precio": 1399000,
  "stock": 20,
  "active": true
}
```

## 7) Eliminar producto (ADMIN)

DELETE /api/v1/productos/1

Headers

```
Authorization: Bearer <access-jwt>
```

Respuesta 204 (sin cuerpo)
