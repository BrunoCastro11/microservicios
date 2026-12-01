# Microservicios – Rúbricas FCCh

Dos microservicios Spring Boot 3.3 (Java 17) con base de datos H2 en archivo (se crea sola en `./data`).

| Servicio | Puerto | Consola H2 |
|---|---|---|
| usuarios-service | 8081 | http://localhost:8081/h2-console (JDBC: `jdbc:h2:file:./data/usuarios-db`, user `sa`, sin clave) |
| calificaciones-service | 8082 | http://localhost:8082/h2-console (JDBC: `jdbc:h2:file:./data/calificaciones-db`) |

## Cómo ejecutar

```bash
cd usuarios-service && mvn spring-boot:run          # terminal 1
cd calificaciones-service && mvn spring-boot:run    # terminal 2
mvn test                                            # pruebas (en cada carpeta)
```
(O abrir cada carpeta en IntelliJ / VS Code y ejecutar la clase `*Application`.)

Desde el emulador de Android los servicios se ven en `http://10.0.2.2:8081` y `http://10.0.2.2:8082`.

## usuarios-service  (`/api/usuarios`)

| Método | Ruta | Descripción |
|---|---|---|
| POST | `/api/usuarios` | Registro `{nombre, correo, contrasena, rol}` → 201 |
| POST | `/api/usuarios/login` | `{correo, contrasena}` → 200 / 404 (correo) / 401 (contraseña) |
| GET | `/api/usuarios` | Listar |
| GET | `/api/usuarios/{id}` | Obtener |
| PUT | `/api/usuarios/{id}` | Editar `{nombre, contrasena?}` |
| DELETE | `/api/usuarios/{id}` | Eliminar → 204 |

Usuarios de prueba (se cargan al iniciar con la BD vacía): `docente.demo@gmail.com / docente123`, `instructor.demo@gmail.com / instructor123`.
Las contraseñas se guardan con BCrypt y nunca se devuelven.

## calificaciones-service  (`/api/alumnos`, `/api/calificaciones`)

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/api/alumnos?propietario=correo` | Alumnos del docente |
| POST | `/api/alumnos` | `{nombre, propietario}` → 201 / 409 si está repetido |
| PUT | `/api/alumnos/{id}` | `{nombre}` |
| DELETE | `/api/alumnos/{id}` | Elimina alumno y sus notas |
| GET | `/api/alumnos/{id}/calificaciones` | Notas de un alumno |
| GET | `/api/calificaciones?propietario=correo` | Todas las notas del docente |
| POST | `/api/calificaciones` | `{alumnoId, evaluacion, nota (1.0–7.0), comentario}` |
| PUT | `/api/calificaciones/{id}` | `{evaluacion, nota, comentario}` |
| DELETE | `/api/calificaciones/{id}` | Eliminar → 204 |

## Formato de errores

Siempre `{"errores": {"campo": "mensaje"}}` con 400 (validación), 401, 404 o 409. Los mensajes son los mismos que muestra hoy la app, así que se pueden pintar directo en cada campo.

## Prueba rápida con curl

```bash
curl -X POST localhost:8081/api/usuarios/login -H "Content-Type: application/json" \
  -d '{"correo":"docente.demo@gmail.com","contrasena":"docente123"}'
curl -X POST localhost:8082/api/alumnos -H "Content-Type: application/json" \
  -d '{"nombre":"Pedro Gomez","propietario":"docente.demo@gmail.com"}'
```
