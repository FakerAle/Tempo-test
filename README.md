# Ejecución del Proyecto con Docker Compose

Este documento describe cómo ejecutar el sistema **Tempo** completo (**Backend + Frontend + Base de Datos**) utilizando **Docker Compose**, siguiendo una arquitectura clara y nombres de servicios consistentes.

## Servicios incluidos

El entorno Docker levanta los siguientes servicios:

*   **tempo-db**: Base de datos PostgreSQL.
*   **tempo-api**: Backend (API REST desarrollada con Spring Boot).
*   **tempo-web**: Frontend (Aplicación web desarrollada con React y Vite).

Todos los servicios se ejecutan dentro de la misma red Docker para permitir la comunicación interna entre ellos.

## Requisitos previos

Antes de ejecutar el proyecto, asegúrese de tener instalado:

*   Docker (versión 20 o superior).
*   Docker Compose (v2 o superior).

Puede verificar la instalación con los siguientes comandos:

```bash
docker --version
docker compose version
```

## Estructura esperada del proyecto

```text
tempo_project/
├── tempo/
│   ├── Dockerfile
│   └── src/
├── tempo-front/
│   ├── Dockerfile
│   ├── .env
│   └── src/
└── docker-compose.yml
```


## Variables de entorno

### Backend (tempo-api)

El backend utiliza las siguientes variables de entorno para conectarse a la base de datos PostgreSQL:

*   DB_HOST=tempo-db
*   DB_PORT=5432
*   DB_NAME=tempodb
*   DB_USER=admin
*   DB_PASSWORD=123456

Estas variables son inyectadas directamente desde el archivo `docker-compose.yml`.

### Frontend (tempo-web)

El frontend utiliza un archivo `.env` ubicado en la carpeta `tempo-front/`:

*   VITE_API_URL=http://tempo-api:8080/api

Este valor permite que el frontend consuma la API del backend dentro de la red Docker.

## Ejecución con Docker Compose

Desde la raíz del proyecto, ejecutar el siguiente comando:

```bash
docker compose up --build
```

Este comando realizará automáticamente las siguientes acciones:

1.  Construirá las imágenes del backend y del frontend.
2.  Iniciará el contenedor de PostgreSQL (tempo-db).
3.  Esperará a que la base de datos esté lista (healthcheck).
4.  Levantará el backend (tempo-api).
5.  Levantará el frontend (tempo-web).

## Detener los servicios

Para detener todos los contenedores:

```bash
docker compose down
```

Para detener los contenedores y eliminar los volúmenes (incluyendo la base de datos):

```bash
docker compose down -v
```

## URLs disponibles

Una vez levantado el entorno, los servicios estarán disponibles en:

*   **Frontend**: http://localhost:5173
*   **Backend**: http://localhost:8080
*   **API**: http://localhost:8080/api
*   **Swagger**: http://localhost:8080/swagger-ui/index.html

## Verificación de contenedores

Para verificar que los contenedores estén en ejecución:

```bash
docker compose ps
```

Para ver los logs de un servicio específico:

```bash
docker compose logs tempo-api
docker compose logs tempo-web
docker compose logs tempo-db
```