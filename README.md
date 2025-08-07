# ForoHub API

Esta es una API REST para un foro de discusión (ForoHub) desarrollada con Spring Boot para el Challenge de alura LATAM. Permite a los usuarios crear y participar en discusiones sobre diversos cursos, compartir conocimientos y resolver dudas.

## 📋 Características Principales

### Operaciones CRUD de Tópicos:

- ✅ Registrar un nuevo tópico
- ✅ Mostrar todos los tópicos
- ✅ Mostrar los 10 tópicos más recientes
- ✅ Detallar un tópico específico
- ✅ Actualizar un tópico
- ✅ Eliminar un tópico

### Seguridad:

- ✅ Autenticación con JWT
- ✅ Contraseñas encriptadas con BCrypt
- ✅ Protección de endpoints
- ✅ Registro de usuarios

### Gestión de Contenido:

- ✅ Administración de cursos
- ✅ Sistema de respuestas
- ✅ Documentación API con Springdoc

## 🛠️ Requisitos Previos

1. Java 17+
2. MySQL
3. Maven

## ⚙️ Configuración de la Base de Datos

1. Asegúrate de tener MySQL instalado y ejecutándose
2. Crea una base de datos llamada `foro-hub-api`
3. La aplicación se conectará automáticamente usando las credenciales configuradas en `application.properties`

```spring.application.name=forohub

spring.datasource.url=jdbc:mysql://localhost/foro-hub-api
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.username=usuario_mysql
spring.datasource.password=clave_mysql

spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
#spring.jpa.hibernate.ddl-auto=validate

server.error.include-stacktrace=never

# Configuracion JWT
api.security.token.secret=${JWT_SECRET:123456}

spring.jpa.hibernate.naming.physical-strategy=org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl
spring.jpa.hibernate.naming.implicit-strategy=org.hibernate.boot.model.naming.ImplicitNamingStrategyLegacyJpaImpl 
```

4. Las migraciones de Flyway se ejecutarán automáticamente al iniciar la aplicación

## 🚀 Cómo ejecutar la aplicación

1. Clona el repositorio
2. Asegúrate de tener Java 17+ instalado
3. Ejecuta: `./mvnw spring-boot:run`
4. La aplicación estará disponible en `http://localhost:8080`

## 🔄 Flujo de Uso

### 1️⃣ Registro e Inicio de Sesión

#### Registrar un nuevo usuario

```http
POST /usuarios
Content-Type: application/json

{
    "nombre": "Usuario Test",
    "email": "test@test.com",
    "password": "test123",
    "perfilNombre": "USER"
}
```

#### Iniciar sesión

```bash
POST /login
Content-Type: application/json

{
    "email": "test@test.com",
    "password": "test123"
}
```

**Respuesta:**

```json
{
  "tokenJWT": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

#### Crear un curso

```bash
POST /cursos
Content-Type: application/json

{
    "curso" : "Java"
}
```

**Respuesta:**

``` json
{
    "id": 2,
    "curso": "Java"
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
|   ├── perfil/         # Entidad Perfil
│   ├── respuesta/      # Entidad Respuesta
│   ├── topico/         # Entidad Tópico y servicios
│   ├── usuario/        # Entidades Usuario  
|   └── validaciones    # Reglas de negocio
└── infra/              # Capa de infraestructura
    ├── repository/     # Repositorios JPA
    └── security/       # Configuración de seguridad
        ├── SecurityConfig.java
        ├── SecurityFilter.java
        ├── TokenService.java
        └── DTOs de autenticación
   └── springdoc # Documentación de la API   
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
