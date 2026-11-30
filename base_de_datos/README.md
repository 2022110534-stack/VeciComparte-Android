# Base de datos - VeciComparte

Esquema derivado de `DatabaseHelper.java` (SQLite, version 5).

- `esquema.sql`: estructura real de las tablas `objetos`, `solicitudes` y `usuarios`.
- `datos_prueba.sql`: registros **ficticios** de objetos y solicitudes para demostracion.

## Uso

En una base de datos SQLite **nueva**, ejecutar primero `esquema.sql` y luego `datos_prueba.sql`. No ejecutar los INSERT de prueba repetidamente sobre una base con informacion real.

La aplicacion Android crea y actualiza su propia base de datos con `SQLiteOpenHelper`. Estos archivos son un entregable documental; no deben reemplazar una base de datos ya existente de la aplicacion.

No se incluyen cuentas de ejemplo: el hash de contrasena debe generarse mediante el flujo real de registro de la aplicacion (PBKDF2). Los valores de ubicacion y los objetos de ejemplo son ficticios.

Nota: el codigo actual almacena `solicitudes.objeto` como texto, no como clave foranea a `objetos.id`. Tampoco se declara una relacion por clave foranea entre usuarios y objetos.
