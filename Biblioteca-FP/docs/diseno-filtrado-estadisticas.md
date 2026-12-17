# Diseño de filtrado de estado y estadísticas (v1.2)

## 1. Objetivo
Ampliar `Biblioteca` para consultar libros filtrados por disponibilidad (disponibles o prestados) y mostrar un resumen estadístico del catálogo.

## 2. Comportamiento previsto
- Filtrar devolviendo una lista de `Libro` según si están disponibles o prestados.
- Calcular totales: número total de libros, disponibles y prestados.
## 3. Integración en consola
- Añadir opción `7. Filtrar por estado` en `Main.java` (1: Disponibles, 2: Prestados).
- Añadir opción `8. Ver estadísticas` mostrando total, disponibles y prestados.