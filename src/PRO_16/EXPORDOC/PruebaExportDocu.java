package PRO_16.EXPORDOC;
//Clase de prueba para demostrar la funcionalidad de exportacion de documentos
//utiliza las clases ExportadorPdf y ExportadorWord que implementan la interfaz ExportadorDocumento
//cumple con el principio de inversion de dependencias, ya que depende de la abstraccion
//ExportadorDocumento en lugar de depender de clases concretas.

public class PruebaExportDocu {
    public static void main(String[] args) {
        GestorDocumentos gestor = new GestorDocumentos();
        
        ExportadorDocumento exportadorPdf = new ExportadorPdf();
        ExportadorDocumento exportadorWord = new ExportadorWord();
        
        String contenido = "Este es el contenido del documento.";
        
        gestor.exportarDocumento(exportadorPdf, contenido);
        gestor.exportarDocumento(exportadorWord, contenido);
    }
    
}
