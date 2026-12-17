# Batería final de pruebas y comprobación integral (v1.3)

## Casos de prueba finales
- **CPF-01:** Intentar prestar un libro con nombre de prestatario vacío o en blanco y comprobar que se rechaza la operación.
- **CPF-02:** Comprobar el flujo completo de búsqueda (`6`), filtrado por estado (`7`) y estadísticas (`8`) sobre el catálogo.
- **CPF-03:** Salir de la aplicación con la opción `0` y verificar que muestra el resumen estadístico final y el mensaje de despedida.
## Resultado de comprobación
- Compilación limpia de `Libro.java`, `Biblioteca.java` y `Main.java` con `javac -encoding UTF-8`.
- Validaciones, filtrado, estadísticas y cierre de sesión verificados en consola.