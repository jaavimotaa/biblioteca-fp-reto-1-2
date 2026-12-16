# Diseño de búsqueda en el catálogo (v1.1)

## 1. Objetivo
Permitir buscar libros en `Biblioteca` por título o autor sin modificar el modelo inmutable `Libro`.

## 2. Comportamiento previsto
- Búsqueda insensible a mayúsculas y minúsculas (`toLowerCase()`).
- Coincidencia parcial sobre título o autor.
- Devolver una lista de `Libro` coincidentes (vacía si no hay resultados).