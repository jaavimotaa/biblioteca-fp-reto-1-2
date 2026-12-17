# Pruebas de filtrado por estado y estadísticas (v1.2)

## Casos de prueba previstos
- **CP-01:** Filtrar por disponibles (`1`) y comprobar que solo aparecen los libros sin prestar.
- **CP-02:** Filtrar por prestados (`2`) y verificar que muestra los libros prestados y su prestatario.
- **CP-03:** Introducir un estado distinto de `1` o `2` en la opción `7` y comprobar el mensaje de aviso.
- **CP-04:** Ejecutar la opción `8` de estadísticas y validar que `Total == Disponibles + Prestados`.
## Ejecución y comprobación
- Compilado `Libro.java`, `Biblioteca.java` y `Main.java` con `javac -encoding UTF-8`.
- Comprobado el filtrado por disponibilidad, validación de entrada en opción `7` y recuento en opción `8`.