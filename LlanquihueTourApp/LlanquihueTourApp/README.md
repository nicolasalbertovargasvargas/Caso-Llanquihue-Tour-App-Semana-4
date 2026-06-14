# LlanquihueTourApp

## Descripción

Aplicación que gestiona el catálogo de tours de la agencia **Llanquihue Tour**, ubicada en la Región de Los Lagos. El sistema lee los datos de los tours desde un archivo de texto (`tours.txt`), construye una lista de objetos `Tour` y permite recorrer y filtrar dicha lista según distintas condiciones (tipo de tour y precio), para apoyar la organización de catálogos según las preferencias de los clientes.

---

## Estructura de carpetas y clases

```
LlanquihueTourApp/
├── src/
│   ├── model/
│   │   └── Tour.java         → Clase de datos (nombre, ubicación, tipo, precio)
│   ├── data/
│   │   └── GestorDatos.java  → Lee tours.txt y construye el ArrayList<Tour>
│   └── ui/
│       └── Main.java         → Clase principal: recorrido y filtrado
└── resources/
    └── tours.txt             → Datos de los tours (separados por ;)
```

### Formato del archivo tours.txt

Cada línea representa un tour con el formato:

```
nombre;ubicacion;tipo;precio
```

Ejemplo:

```
Ruta Gastronomica Frutillar;Frutillar;Gastronomico;25000
```

---

## Funcionamiento del programa

1. **Lectura de datos:** `GestorDatos` lee el archivo `resources/tours.txt` línea por línea, separa los campos con `.split(";")` y crea un objeto `Tour` por cada línea válida, almacenándolos en un `ArrayList<Tour>`.
2. **Recorrido:** `Main` recorre la lista completa y muestra todos los tours por consola usando `toString()`.
3. **Filtrado por tipo:** se muestran solo los tours cuyo tipo sea `"Gastronomico"`.
4. **Filtrado por precio:** se muestran solo los tours con precio mayor a `$20.000`.

---

## Instrucciones para ejecutar

### En NetBeans

1. Abre NetBeans IDE.
2. Ve a **File → Open Project** y selecciona la carpeta `LlanquihueTourApp`.
3. Haz clic derecho sobre el proyecto → **Build** (o `F11`).
4. Haz clic derecho sobre el proyecto → **Run** (o `F6`).
5. La salida se mostrará en la consola de NetBeans.

> **Importante:** el archivo `tours.txt` debe estar en la carpeta `resources/` dentro de la raíz del proyecto, ya que `Main` lo lee con la ruta relativa `resources/tours.txt`. NetBeans ejecuta el programa desde la raíz del proyecto por defecto, por lo que esta ruta funciona sin configuración adicional.

### Desde línea de comandos

```bash
# Compilar
javac -d out src/model/Tour.java src/data/GestorDatos.java src/ui/Main.java

# Ejecutar (desde la raíz del proyecto, donde está la carpeta resources/)
java -cp out ui.Main
```

---

## Autor

- **Nombre:** Nicolás Vargas  
- **Asignatura:** Desarrollo Orientado a Objetos I  
- **Institución:** DuocUC Online  
- **Semana:** 4 – Experiencia 2
