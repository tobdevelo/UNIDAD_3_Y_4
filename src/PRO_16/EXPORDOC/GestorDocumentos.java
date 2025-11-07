package PRO_16.EXPORDOC;

public class GestorDocumentos {
    
    public void exportarDocumento(ExportadorDocumento exportador, String texto) {
        // El gestor no sabe si es PDF, Word o Excel. Solo sabe que puede "exportar".
        exportador.exportar(texto);
    }
    
}
