# ForoHub API

Esta es una API REST para un foro de discusión (ForoHUb) desarrollada con Spring Boot.

## Funcionalidades Implementadas

### Operaciones CRUD de Tópicos:

- ✅ Registrar un nuevo tópico
- ✅ Mostrar todos los tópicos
- ✅ Detallar un tópico específico
- ✅ Actualizar un tópico
- ✅ Eliminar un tópico

### Seguridad:

- ✅ Autenticación con JWT
- ✅ Contraseñas encriptadas con BCrypt
- ✅ Protección de endpoints
- ✅ Registro de usuarios

## Configuración de la Base de Datos

1. Asegúrate de tener MySQL instalado y ejecutándose
2. Crea una base de datos llamada `foro-hub-api`
3. La aplicación se conectará automáticamente usando las credenciales configuradas en `application.properties`
4. Las migraciones de Flyway se ejecutarán automáticamente al iniciar la aplicación

## Cómo ejecutar la aplicación

1. Clona el repositorio
2. Asegúrate de tener Java 21 instalado
3. Ejecuta: `./mvnw spring-boot:run`
4. La aplicación estará disponible en `http://localhost:8080`

## Endpoints de la API

### Autenticación

#### Registrar un nuevo usuario

```bash
POST /usuarios
Content-Type: application/json

{
    "nombre": "Juan Pérez",
    "email": "juan@email.com",
    "password": "password123"
}
```

#### Iniciar sesión

```bash
POST /login
Content-Type: application/json

{
    "email": "juan@email.com",
    "password": "password123"
}
```

**Respuesta:**

```json
{
  "tokenJWT": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

### Tópicos (Requieren autenticación)

#### Registrar un nuevo tópico

```bash
POST /topicos
Authorization: Bearer {tokenJWT}
Content-Type: application/json

{
    "titulo": "Mi primer tópico",
    "mensaje": "Este es el contenido de mi tópico",
    "cursoId": 1,
    "usuarioId": 1
}
```

#### Listar todos los tópicos

```bash
GET /topicos
Authorization: Bearer {tokenJWT}
```

#### Obtener un tópico específico

```bash
GET /topicos/{id}
Authorization: Bearer {tokenJWT}
```

#### Actualizar un tópico

```bash
PUT /topicos/{id}
Authorization: Bearer {tokenJWT}
Content-Type: application/json

{
    "titulo": "Tópico actualizado",
    "mensaje": "Contenido actualizado",
    "cursoId": 1,
    "usuarioId": 1
}
```

#### Eliminar un tópico

```bash
DELETE /topicos/{id}
Authorization: Bearer {tokenJWT}
```

## Estructura del Proyecto

```
src/main/java/com/aluracursos/forohub/
├── controller/          # Controladores REST
├── domain/             # Entidades y lógica de negocio
│   ├── curso/          # Entidad Curso
│   ├── respuesta/      # Entidad Respuesta
│   ├── topico/         # Entidad Tópico y servicios
│   └── usuario/        # Entidades Usuario y Perfil
└── infra/              # Capa de infraestructura
    ├── repository/      # Repositorios JPA
    └── security/       # Configuración de seguridad
        ├── SecurityConfig.java
        ├── SecurityFilter.java
        ├── TokenService.java
        └── DTOs de autenticación
```

## Seguridad

- **JWT**: Los tokens JWT se utilizan para la autenticación
- **BCrypt**: Las contraseñas se encriptan con BCrypt
- **Protección de endpoints**: Todos los endpoints excepto `/login` y `/usuarios` requieren autenticación
- **Sesiones stateless**: No se mantienen sesiones en el servidor

## Próximos Pasos

- [ ] Implementar roles y permisos más granulares
- [ ] Agregar validaciones más robustas
- [ ] Implementar manejo de respuestas a tópicos
- [ ] Agregar tests unitarios y de integración
