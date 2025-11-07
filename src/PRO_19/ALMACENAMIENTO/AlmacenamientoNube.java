package PRO_19.ALMACENAMIENTO;

public class AlmacenamientoNube implements Almacenamiento {
private String datos; // variable para simular el almacenamiento en la nube
    @Override
    public void guardarArchivo(String nombre, String contenido) {
        System.out.println("Almacenando datos en la nube: " + datos);
    }
    @Override
    public String recuperarArchivo() {
        System.out.println("Recuperando datos de la nube...");
        return "Datos recuperados de la nube";
    }
    
}
