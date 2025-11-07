package PRO_16.EXPORDOC;

public class ExportadorWord implements ExportadorDocumento {
    @Override
    public void exportar(String contenido) {
        System.out.println("Exportando contenido a Word: " + contenido);
    }
    
}
