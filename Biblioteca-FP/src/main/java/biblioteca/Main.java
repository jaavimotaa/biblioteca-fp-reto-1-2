package biblioteca;

import java.util.Scanner;

/** Interfaz de consola. */
public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.agregar("Don Quijote de la Mancha", "Miguel de Cervantes");
        biblioteca.agregar("La metamorfosis", "Franz Kafka");
        try (Scanner entrada = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== Biblioteca-FP v1.0 ===");
              System.out.println("1. Listar libros\n2. Añadir libro\n3. Prestar libro\n4. Devolver libro\n5. Eliminar libro\n6. Buscar libros\n7. Filtrar por estado\n8. Ver estadísticas\n0. Salir");
                System.out.print("Opción: ");
                if (!entrada.hasNextLine()) return;
                String opcion = entrada.nextLine().strip();
                try {
                    switch (opcion) {
                        case "1" -> {
                            if (biblioteca.listar().isEmpty()) System.out.println("Catálogo vacío.");
                            for (Libro libro : biblioteca.listar()) {
                                String estado = libro.disponible() ? "Disponible" : "Prestado a " + libro.prestatario();
                                System.out.printf("%d | %s | %s | %s%n", libro.id(), libro.titulo(), libro.autor(), estado);
                            }
                        }
                        case "2" -> {
                            String titulo = leer(entrada, "Título: ");
                            String autor = leer(entrada, "Autor: ");
                            Libro libro = biblioteca.agregar(titulo, autor);
                            System.out.println("Libro añadido. ID: " + libro.id());
                        }
                        case "3" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));
                            String persona = leer(entrada, "Nombre del prestatario: ");
                            System.out.println(biblioteca.prestar(id, persona) ? "Préstamo registrado." : "Libro inexistente o no disponible.");
                        }
                        case "4" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));
                            System.out.println(biblioteca.devolver(id) ? "Devolución registrada." : "Libro inexistente o no prestado.");
                        }
                     case "5" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));
                            System.out.println(biblioteca.eliminar(id) ? "Libro eliminado." : "Libro inexistente o prestado.");
                        }
                        case "6" -> {
                            String consulta = leer(entrada, "Título o autor a buscar: ");
                            var resultados = biblioteca.buscar(consulta);
                            if (resultados.isEmpty()) {
                                System.out.println("No se encontraron libros.");
                            } else {
                                for (Libro libro : resultados) {
                                    String estado = libro.disponible() ? "Disponible" : "Prestado a " + libro.prestatario();
                                    System.out.printf("%d | %s | %s | %s%n", libro.id(), libro.titulo(), libro.autor(), estado);
                                }
                            }
                        }
                        case "7" -> {
                            String tipo = leer(entrada, "Estado (1 = Disponibles, 2 = Prestados): ").trim();
                            if (!tipo.equals("1") && !tipo.equals("2")) {
                                System.out.println("Estado no válido. Usa 1 o 2.");
                            } else {
                                boolean disponibles = tipo.equals("1");
                                var filtrados = biblioteca.filtrarPorDisponibilidad(disponibles);
                                if (filtrados.isEmpty()) {
                                    System.out.println("No hay libros en ese estado.");
                                } else {
                                    for (Libro libro : filtrados) {
                                        String estado = libro.disponible() ? "Disponible" : "Prestado a " + libro.prestatario();
                                        System.out.printf("%d | %s | %s | %s%n", libro.id(), libro.titulo(), libro.autor(), estado);
                                    }
                                }
                            }
                        }
                        case "8" -> System.out.println(biblioteca.estadisticas());
                       case "0" -> {
                            System.out.println("Resumen final -> " + biblioteca.estadisticas());
                            System.out.println("Hasta pronto.");
                            return;
                        }
                        default -> System.out.println("Opción no válida.");
                    }
                } catch (IllegalArgumentException ex) {
                    System.out.println("Entrada no válida: " + ex.getMessage());
                } catch (java.util.NoSuchElementException ex) {
                    return;
                }
            }
        }
    }

    private static String leer(Scanner entrada, String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine();
    }
}
