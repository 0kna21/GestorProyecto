# API REST de gestión de proyectos

API Spring Boot para consultar y modificar proyectos, programadores y tecnologías.

## Puesta en marcha

1. Crea la base de datos ejecutando el esquema que ya está en `src/main/resources/db/db.sql`.
2. Crea un archivo `.env` en la raíz del proyecto con las credenciales de MySQL:

   ```properties
   DB_USERNAME=root
   DB_PASSWORD=tu_contraseña
   ```

3. Abre el proyecto en IntelliJ y ejecuta `GestorProyectoApplication`.

La aplicación se conecta a `proyectosdb` y tiene `ddl-auto: none`, por lo que JPA no modifica el esquema. La documentación interactiva está en `http://localhost:8080/swagger-ui.html`.

## Modelo de datos

```text
status 1 ─── n projects n ─── m technologies
                         └─── m developers
```

Cada proyecto tiene un estado. Los proyectos se relacionan con tecnologías y programadores mediante `technologies_used_in_projects` y `developers_worked_on_projects`.

## Endpoints

La ruta base es `/api/v1`.

| Método | Ruta | Descripción | Respuestas |
| --- | --- | --- | --- |
| GET | `/projects` | Lista proyectos con estado, tecnologías y programadores. | 200 |
| GET | `/projects/{word}` | Busca por palabra incluida en el nombre. | 200 |
| POST | `/projects` | Crea un proyecto. | 201, 404 si una referencia no existe |
| PUT | `/projects/{id}` | Sustituye los datos y relaciones del proyecto. | 200, 404 |
| DELETE | `/projects/{id}` | Elimina el proyecto y sus vínculos. | 204, 404 |
| POST | `/developers` | Crea un programador. | 201 |
| DELETE | `/developers/{id}` | Elimina un programador sin proyectos asignados. | 204, 404, 409 |
| POST | `/technologies` | Crea una tecnología. | 201 |
| DELETE | `/technologies/{id}` | Elimina una tecnología sin proyectos asignados. | 204, 404, 409 |

Ejemplo para crear un proyecto (las relaciones se indican con sus identificadores):

```json
{
  "projectName": "Mi proyecto",
  "description": "Descripción",
  "startDate": "2026-12-01",
  "endDate": null,
  "repositoryUrl": "https://github.com/usuario/proyecto",
  "demoUrl": null,
  "picture": null,
  "statusId": 1,
  "technologyIds": [1, 2],
  "developerIds": [1]
}
```

En `PUT`, se envía la misma estructura; `technologyIds` y `developerIds` sustituyen las relaciones actuales. Las listas omitidas o nulas se guardan vacías. Si `statusId` es nulo, el proyecto queda sin estado.

Los errores de identificadores inexistentes devuelven 404. El borrado de programadores o tecnologías asignados se rechaza con 409 para conservar los vínculos existentes. Los errores se devuelven como un mensaje JSON, sin mostrar la traza de Java.

## Estructura

El código sigue el patrón controlador–servicio–repositorio. Los DTOs forman las respuestas sin exponer las relaciones internas de JPA. La conversión de proyectos se hace en `ProjectConverter`.
