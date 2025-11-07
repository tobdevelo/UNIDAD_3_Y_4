package PRO_19.ALMACENAMIENTO;
// interfaz que define los metodos para el almacenamiento de datos
public interface Almacenamiento {
    void guardarArchivo(String nombre, String contenido); // guardar el contenido en un archivo   
    String recuperarArchivo(); // recuperar el contenido del archivo
}
