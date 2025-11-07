package PRO_19.REPORTES;

public class ReportePdf implements GeneradorReporte {
    @Override
    public void generarReporte(String datos) {
        System.out.println("Iniciando generación de reporte PDF...");
        System.out.println("Generando reporte PDF con los datos: " + datos);
        System.out.println("Reporte .pdf creado con exito");
    }
}
