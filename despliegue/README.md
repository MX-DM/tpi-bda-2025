# Directorio para manejar el despliegue de los contenedores y la lógica detras.

## Como levantar el entorno?

1) Si tenés Windows, instalá [Docker Desktop](https://docs.docker.com/desktop/setup/install/windows-install/) para Windows.

2)  Comando para levantar todo:
```bash
docker compose up --build api-gateway ms-solicitudes solicitudesdb keycloak keycloakdb
```
Especifíco qué levantar en el build porque ms-logistica no está listo todavía y seguramente traiga fallas que no incumben en este momento.

3) Si querés hacer cambios tenes que desde la misma terminal que ejecutaste el comando del punto 2:
```bash
Ctrl+C
```
Y luego borrar los volúmenes creados para volver a poder ejecutar los comandos del paso 2:
```bash
docker compose down -v
```
Esto se debe a que ms-solicitudes carga la base de datos cuando se lo levanta y se producen fallos internos si intenta cargar la base de datos de nuevo (que ya fue seedeada anteriormente).

