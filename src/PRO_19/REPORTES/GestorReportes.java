package PRO_19.REPORTES;

public class GestorReportes {
    private GeneradorReporte generadorReporte;
// el gestor depende de la abstracción GeneradorReporte
// y no de implementaciones concretas
    public GestorReportes(GeneradorReporte generadorReporte) {
        this.generadorReporte = generadorReporte;
    }
// el gestor puede trabajar con cualquier implementación de GeneradorReporte
// como ReportePdf o ReporteExcel sin necesidad de modificar su código
// esto cumple con el principio de inversion de dependencias
// ya que GestorReportes depende de la abstracción (interfaz GeneradorReporte)
// y no de implementaciones concretas.
    public void crearReporte(String datos) {
        generadorReporte.generarReporte(datos);
    }
    public void crearReporteDeVentas(String datos) {
        System.out.println("Generando reporte de ventas...");
        generadorReporte.generarReporte(datos);// delega la generación del reporte a la implementación concreta
        // no importa si es pdf o excel el generador reportes solo llama al metodo generarReporte()
        // y el programa funciona correctamente
    }
}
