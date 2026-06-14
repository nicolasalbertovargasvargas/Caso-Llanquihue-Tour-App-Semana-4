package ui;

import data.GestorDatos;
import model.Tour;
import java.util.ArrayList;

/**
 * Clase principal del sistema LlanquihueTourApp.
 *
 * **Punto de entrada del programa. Lee los tours desde el archivo
 * tours.txt, los almacena en un ArrayList, recorre la colección
 * mostrando todos los elementos y aplica filtros según distintas
 * condiciones (tipo de tour y precio).**
 *
 * @author Nicolás Vargas
 * 
 */
public class Main {

    /**
     * Método principal que ejecuta el sistema.
     *
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {

        System.out.println("==============================================");
        System.out.println("   CATALOGO DE TOURS - LLANQUIHUE TOUR       ");
        System.out.println("==============================================\n");

        // ======================================================
        // 1.0 Leer los datos del archivo y crear la lista de tours
        // ======================================================

        // 1.1 Crear instancia del gestor de datos
        GestorDatos gestor = new GestorDatos();

        // 1.2 Leer el archivo tours.txt desde la carpeta resources/
        ArrayList<Tour> tours = gestor.leerTours("resources/tours.txt");

        // ======================================================
        // 2.0 Recorrido: mostrar todos los tours cargados
        // ======================================================
        System.out.println("--- LISTADO COMPLETO DE TOURS ---");

        // 2.1 Recorrer la lista con un for-each
        for (Tour i : tours) {
            // 2.1.1 toString() se llama automáticamente al usar println()
            System.out.println(i);
        }

        // ======================================================
        // 3.0 Filtrado por tipo: tours gastronómicos
        // ======================================================
        System.out.println("\n--- TOURS DE TIPO GASTRONOMICO ---");

        // 3.1 Recorrer la lista filtrando por tipo
        for (Tour i : tours) {
            // 3.1.1 Comparar el tipo de tour (ignorando mayúsculas/minúsculas)
            if (i.getTipo().equalsIgnoreCase("Gastronomico")) {
                System.out.println(i);
            }
        }

        // ======================================================
        // 4.0 Filtrado por precio: tours con precio mayor a 20000
        // ======================================================
        System.out.println("\n--- TOURS CON PRECIO MAYOR A $20.000 ---");

        // 4.1 Recorrer la lista filtrando por precio
        for (Tour i : tours) {
            // 4.1.1 Comparar el precio del tour
            if (i.getPrecio() > 20000) {
                System.out.println(i);
            }
        }

        System.out.println("\n==============================================");
        System.out.println("   FIN DEL SISTEMA                           ");
        System.out.println("==============================================");
    }
}
