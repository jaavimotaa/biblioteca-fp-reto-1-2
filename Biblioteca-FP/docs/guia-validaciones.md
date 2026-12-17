# Guía de validaciones y uso final (v1.3)

## 1. Objetivo
Documentar las reglas de validación aplicadas en la gestión del catálogo y préstamos para evitar datos inconsistentes antes de cerrar la versión final.

## 2. Reglas de validación
- Los campos de texto (título, autor, búsqueda y prestatario) no pueden estar vacíos ni contener solo espacios.
- No se permite eliminar un libro que se encuentre actualmente prestado.
- La búsqueda y el filtrado distinguen correctamente entre libros disponibles y prestados.
## 3. Resumen de uso en consola
- Opciones `1`–`5`: Gestión básica del catálogo (listar, añadir, prestar, devolver y eliminar).
- Opción `6`: Búsqueda insensible a mayúsculas por título o autor.
- Opciones `7`–`8`: Filtrado por disponibilidad y visualización de estadísticas.