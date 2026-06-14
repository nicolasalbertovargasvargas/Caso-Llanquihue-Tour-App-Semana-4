package model;

/**
 * Clase que representa un tour ofrecido por la agencia Llanquihue Tour.
 *
 * **Contiene los datos básicos de un tour: nombre, ubicación (comuna),
 * tipo de tour (gastronómico, lacustre, cultural, naturaleza, etc.) y
 * precio en pesos chilenos. Cada objeto Tour se construye a partir de
 * una línea leída desde el archivo tours.txt.**
 *
 * @author Nicolás Vargas
 * 
 */
public class Tour {

    // 1.0 Atributos privados de la clase Tour
    /** 1.1 Nombre del tour */
    private String nombre;

    /** 1.2 Comuna o ubicación donde se realiza el tour */
    private String ubicacion;

    /** 1.3 Tipo de tour (Gastronomico, Lacustre, Cultural, Naturaleza, etc.) */
    private String tipo;

    /** 1.4 Precio del tour en pesos chilenos */
    private double precio;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     *
     * @param nombre    Nombre del tour
     * @param ubicacion Comuna o ubicación
     * @param tipo      Tipo de tour
     * @param precio    Precio en pesos chilenos
     */
    public Tour(String nombre, String ubicacion, String tipo, double precio) {
        // 2.1.1 Asignar nombre
        this.nombre = nombre;
        // 2.1.2 Asignar ubicación
        this.ubicacion = ubicacion;
        // 2.1.3 Asignar tipo
        this.tipo = tipo;
        // 2.1.4 Asignar precio
        this.precio = precio;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     * Inicializa los atributos con valores vacíos o en cero.
     */
    public Tour() {
        // 2.2.1 Valores por defecto
        this.nombre = "";
        this.ubicacion = "";
        this.tipo = "";
        this.precio = 0.0;
    }

    // =========================================================
    // 3.0 Getters
    // =========================================================

    /**
     * 3.1 Retorna el nombre del tour.
     *
     * @return Nombre del tour
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * 3.2 Retorna la ubicación del tour.
     *
     * @return Comuna o ubicación
     */
    public String getUbicacion() {
        return ubicacion;
    }

    /**
     * 3.3 Retorna el tipo del tour.
     *
     * @return Tipo de tour
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * 3.4 Retorna el precio del tour.
     *
     * @return Precio en pesos chilenos
     */
    public double getPrecio() {
        return precio;
    }

    // =========================================================
    // 4.0 Setters
    // =========================================================

    /**
     * 4.1 Establece el nombre del tour.
     *
     * @param nombre Nombre del tour
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * 4.2 Establece la ubicación del tour.
     *
     * @param ubicacion Comuna o ubicación
     */
    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    /**
     * 4.3 Establece el tipo del tour.
     *
     * @param tipo Tipo de tour
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     * 4.4 Establece el precio del tour.
     *
     * @param precio Precio en pesos chilenos
     */
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    // =========================================================
    // 5.0 Método toString
    // =========================================================

    /**
     * 5.1 Retorna una representación legible del tour.
     *
     * @return Cadena con los datos del tour formateados
     */
    @Override
    public String toString() {
        // 5.1.1 Formato: Nombre | Ubicación | Tipo | Precio
        return "Tour: " + nombre
             + " | Ubicacion: " + ubicacion
             + " | Tipo: " + tipo
             + " | Precio: $" + precio;
    }
}
