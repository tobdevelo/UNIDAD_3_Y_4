package PRO_16.EXPORDOC;

public class ExportadorPdf implements ExportadorDocumento {
    @Override
    public void exportar(String contenido) {
        System.out.println("Exportando contenido a PDF: " + contenido);
    }
    
}
