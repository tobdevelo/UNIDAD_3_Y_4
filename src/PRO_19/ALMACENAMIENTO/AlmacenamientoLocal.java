package PRO_19.ALMACENAMIENTO;

public class AlmacenamientoLocal implements Almacenamiento {
    private String archivoContenido; // variable para simular el almacenamiento en archivo

    @Override
    public void guardarArchivo(String nombre, String contenido) {
        // Simulamos guardar el contenido en un archivo
        this.archivoContenido = contenido;
        System.out.println("Contenido guardado en el archivo: " + nombre);
    }

    @Override
    public String recuperarArchivo() {
        // Simulamos recuperar el contenido del archivo
        System.out.println("Recuperando contenido del archivo...");
        return this.archivoContenido;
    }

    
}
