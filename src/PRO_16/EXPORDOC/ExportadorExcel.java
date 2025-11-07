package PRO_16.EXPORDOC;
//clase que implementa la interfaz ExportadorDocumento para exportar a Excel
//cumple con el principio de abierto/cerrado, ya que se pueden agregar nuevos formatos de exportacion sin modificar las clases existentes.
//agregamos la funcionalidad de exportar a Excel sin cambiar ExportadorPdf
// o ExportadorWord.
//cada clase tiene una unica responsabilidad, 
//cumpliendo con el principio de responsabilidad unica.
public class ExportadorExcel implements ExportadorDocumento {
    @Override
    public void exportar(String contenido) {
        System.out.println("Exportando contenido a Excel: " + contenido);
    }   
    
}
