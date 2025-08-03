# ForoHub API

Esta es una API REST para un foro de discusión desarrollada con Spring Boot.

## Funcionalidades Implementadas

### Operaciones CRUD de Tópicos:

- ✅ Registrar un nuevo tópico
- ✅ Mostrar todos los tópicos
- ✅ Detallar un tópico específico
- ✅ Actualizar un tópico
- ✅ Eliminar un tópico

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

### Tópicos

#### Registrar un nuevo tópico

```bash
POST /topicos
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
```

#### Obtener un tópico específico

```bash
GET /topicos/{id}
```

#### Actualizar un tópico

```bash
PUT /topicos/{id}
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
```

## Próximos Pasos

- [ ] Implementar autenticación con Spring Security
- [ ] Agregar validaciones más robustas
- [ ] Implementar manejo de respuestas a tópicos
- [ ] Agregar tests unitarios y de integración
