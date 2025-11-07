package PRO_19.REPORTES;

public class ReporteExcel implements GeneradorReporte {
@Override
public void generarReporte(String datos) {
    System.out.println("Iniciando generación de reporte Excel...");
    System.out.println("Generando reporte Excel con los datos: " + datos);
    System.out.println("Reporte .xlms creado con exito");
}
}
