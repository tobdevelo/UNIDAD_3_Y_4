package PRO_19.ALMACENAMIENTO;

public class PruebaAlacenamiento {
    public static void main(String[] args) {
    Almacenamiento servicioLocal = new AlmacenamientoLocal();
        GestorArchivos gestorLocal = new GestorArchivos(servicioLocal);
        gestorLocal.procesarArchivo("documento.txt", "Hola mundo");
        
        System.out.println("--- Cambiando a la nube ---");

        // --- Escenario 2: Guardamos en la nube ---
        // ¡No cambiamos NADA en GestorArchivos!
        Almacenamiento servicioNube = new AlmacenamientoNube();
        GestorArchivos gestorNube = new GestorArchivos(servicioNube);
        gestorNube.procesarArchivo("backup.zip", "Datos importantes");
    }
}
