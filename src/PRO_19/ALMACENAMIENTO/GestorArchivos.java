package PRO_19.ALMACENAMIENTO;

public class GestorArchivos {
    private Almacenamiento servicioAlmacenamiento; // dependencia de la interfaz Almacenamiento
// el gestor no depende de implementaciones concretas
    public GestorArchivos(Almacenamiento servicio) {
        this.servicioAlmacenamiento = servicio;// inyeccion de dependencia a traves del constructor
    }
// el gestor puede trabajar con cualquier implementación de Almacenamiento
    public void procesarArchivo(String nombre, String data) {
        servicioAlmacenamiento.guardarArchivo(nombre, data);
        String contenido = servicioAlmacenamiento.recuperarArchivo(); // recuperar el contenido del archivo
        System.out.println("Contenido del archivo procesado: " + contenido);
    }
// esta clase cumple con el principio de inversion de dependencias
// ya que depende de la abstracción (interfaz Almacenamiento)
// y no de implementaciones concretas.

    
}
