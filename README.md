# Aplicación Full Stack de usuarios y productos

El repositorio separa el backend Spring Boot en `backend/` y el frontend Angular en `frontend/`.

El backend se organiza primero por capa y luego por dominio en `backend/src/main/java/com/example/demo/`: `controller/{auth,usuario,producto}`, `service/{auth,usuario,producto}`, `repository/{usuario,producto}`, `entity/{usuario,producto}`, `dto/{auth,usuario,producto,common}`, `mapper/{usuario,producto}` y `exception/{auth,common}`. La configuración general está en `config/` y la configuración JWT en `config/auth/`.

El frontend sigue los mismos nombres de dominio en `frontend/src/app/`: `auth/` contiene el login y el servicio de autenticación, `producto/` contiene la interfaz y el servicio CRUD de productos, y `core/` mantiene guardas, interceptor y tipos compartidos.

## Abrir en VS Code

Abre `usuarios-api.code-workspace` con **File > Open Workspace from File** para que Java importe `backend/` como proyecto Maven y mantenga `frontend/` en el mismo workspace. Si VS Code ya estaba abierto, ejecuta **Java: Clean Java Language Server Workspace** desde la paleta de comandos y recarga la ventana.

## Base de datos SQL Server

Ejecuta los scripts en SQL Server en este orden:

1. `backend/sql/00_database.sql` crea `usuariosdb` si aún no existe.
2. `backend/sql/01_usuarios.sql` crea la tabla `dbo.usuarios`.
3. `backend/sql/02_productos.sql` crea la tabla `dbo.productos`.

Las tablas son independientes y no tienen claves foráneas. Cada una usa `BIGINT IDENTITY(1,1)` para su identificador. Los demás campos y tipos corresponden a las entidades Java del proyecto. Los scripts de tablas se ejecutan una sola vez por base de datos.

Configura `.env` en la raíz a partir de `.env.example`. El login SQL Server `app_admin` debe tener permisos sobre `usuariosdb`; configura su contraseña en `DB_PASSWORD`. No subas `.env` al repositorio.

## Ejecutar backend

Desde la raíz del repositorio:

```powershell
.\.tools\apache-maven\apache-maven-3.10.2\bin\mvn.cmd -f backend\pom.xml spring-boot:run
```

El API se inicia en `http://localhost:8080`. Swagger UI está en `http://localhost:8080/swagger-ui.html`.

## Ejecutar frontend

```powershell
cd frontend
npm.cmd install
npm.cmd start
```

Angular queda disponible en `http://localhost:4200` y usa `frontend/proxy.conf.json` para comunicarse con el backend.

## Pruebas

Desde la raíz, ejecuta las pruebas del backend y frontend:

```powershell
.\.tools\apache-maven\apache-maven-3.10.2\bin\mvn.cmd -f backend\pom.xml test
cd frontend
npm.cmd test -- --watch=false
```
