# Diseño de búsqueda en el catálogo (v1.1)

## 1. Objetivo
Permitir buscar libros en `Biblioteca` por título o autor sin modificar el modelo inmutable `Libro`.

## 2. Comportamiento previsto
- Búsqueda insensible a mayúsculas y minúsculas (`toLowerCase()`).
- Coincidencia parcial sobre título o autor.
- Devolver una lista de `Libro` coincidentes (vacía si no hay resultados).

## 3. Integración en consola
- Añadir opción `6. Buscar libros` en el menú de `Main.java`.
- Solicitar texto de consulta y mostrar coincidencia por ID, título, autor y estado.
- Validar que el criterio de búsqueda no esté en blanco.