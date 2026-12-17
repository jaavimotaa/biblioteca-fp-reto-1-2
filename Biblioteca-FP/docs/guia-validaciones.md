# Guía de validaciones y uso final (v1.3)

## 1. Objetivo
Documentar las reglas de validación aplicadas en la gestión del catálogo y préstamos para evitar datos inconsistentes antes de cerrar la versión final.

## 2. Reglas de validación
- Los campos de texto (título, autor, búsqueda y prestatario) no pueden estar vacíos ni contener solo espacios.
- No se permite eliminar un libro que se encuentre actualmente prestado.
- La búsqueda y el filtrado distinguen correctamente entre libros disponibles y prestados.