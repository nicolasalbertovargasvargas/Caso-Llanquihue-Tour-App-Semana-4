package data;

import model.Tour;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Clase encargada de la gestión de datos del sistema Llanquihue Tour.
 *
 * **Lee el archivo tours.txt ubicado en la carpeta resources/, separa
 * cada línea por punto y coma (;), crea objetos Tour con esos datos
 * y los almacena en un ArrayList para su posterior uso.**
 *
 * @author Nicolás Vargas
 * 
 */
public class GestorDatos {

    // =========================================================
    // 1.0 Método para leer el archivo y construir la lista de tours
    // =========================================================

    /**
     * 1.1 Lee el archivo de tours indicado y construye una lista de
     * objetos Tour a partir de su contenido.
     *
     * **Cada línea del archivo debe tener el formato:
     * nombre;ubicacion;tipo;precio**
     *
     * @param rutaArchivo Ruta del archivo .txt a leer
     * @return ArrayList con los objetos Tour creados
     */
    public ArrayList<Tour> leerTours(String rutaArchivo) {

        // 1.1.1 Crear la lista que almacenará los objetos Tour
        ArrayList<Tour> listaTours = new ArrayList<>();

        // 1.1.2 Intentar abrir y leer el archivo línea por línea
        try (BufferedReader lector = new BufferedReader(new FileReader(rutaArchivo))) {

            String linea;

            // 1.1.3 Leer cada línea hasta llegar al final del archivo
            while ((linea = lector.readLine()) != null) {

                // 1.1.4 Ignorar líneas vacías
                if (linea.trim().isEmpty()) {
                    continue;
                }

                // 1.1.5 Separar los datos de la línea usando ";"
                String[] datos = linea.split(";");

                // 1.1.6 Verificar que la línea tenga los 4 campos esperados
                if (datos.length == 4) {

                    // 1.1.7 Extraer cada dato
                    String nombre = datos[0];
                    String ubicacion = datos[1];
                    String tipo = datos[2];
                    double precio = Double.parseDouble(datos[3]);

                    // 1.1.8 Crear el objeto Tour con los datos leídos
                    Tour tour = new Tour(nombre, ubicacion, tipo, precio);

                    // 1.1.9 Agregar el objeto a la lista
                    listaTours.add(tour);
                } else {
                    // 1.1.10 Avisar si una línea no tiene el formato correcto
                    System.out.println("Linea con formato invalido: " + linea);
                }
            }

        } catch (IOException e) {
            // 1.1.11 Mostrar mensaje si ocurre un error al leer el archivo
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

        // 1.1.12 Retornar la lista de tours generada
        return listaTours;
    }
}
