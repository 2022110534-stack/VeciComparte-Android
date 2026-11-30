-- VeciComparte - Datos ficticios para demostracion.
-- Ejecutar DESPUES de esquema.sql en una base de datos nueva.
-- No incluye usuarios: las contrasenas deben registrarse desde la app
-- para generar hashes PBKDF2 validos.

INSERT INTO objetos (nombre, categoria, ubicacion, descripcion, estado, disponible) VALUES
('Taladro electrico', 'Herramientas', 'Huanuco', 'Taladro disponible para prestamos cortos', 'Bueno', 1),
('Libro de programacion', 'Libros', 'Huanuco', 'Libro introductorio de Java', 'Bueno', 1),
('Escalera plegable', 'Herramientas', 'Amarilis', 'Escalera para tareas domesticas', 'Usado', 1);

INSERT INTO solicitudes (objeto, fecha_inicio, fecha_fin, motivo, estado) VALUES
('Taladro electrico', '2026-11-30', '2026-12-01', 'Instalar una repisa', 'Pendiente'),
('Libro de programacion', '2026-11-30', '2026-12-02', 'Estudiar para una evaluacion', 'Aprobada');
