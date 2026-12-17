# Pruebas de búsqueda en el catálogo (v1.1)

## Casos de prueba previstos
- **CP-01:** Buscar un título existente en minúsculas ("quijote") y obtener coincidencia.
- **CP-02:** Buscar parte del nombre de un autor ("kafka") y comprobar que devuelve el libro.
- **CP-03:** Buscar un texto inexistente ("zzzz") y verificar que devuelve lista vacía.
- **CP-04:** Buscar con cadena vacía o espacios en blanco y comprobar que lanza `IllegalArgumentException`.
## Ejecución y comprobación
- Compilado `Libro.java`, `Biblioteca.java` y `Main.java` con `javac -encoding UTF-8`.
- Verificado el comportamiento de `buscar(consulta)` con coincidencias parciales, sin resultados y entradas en blanco.