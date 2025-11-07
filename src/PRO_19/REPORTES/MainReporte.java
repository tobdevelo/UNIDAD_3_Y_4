package PRO_19.REPORTES;

public class MainReporte {
    public static void main(String[] args) {
        String datos ="1500000";
       GeneradorReporte generadorPDF = new ReportePdf();
        GestorReportes gestor = new GestorReportes(generadorPDF);
        gestor.crearReporteDeVentas(datos);

        System.out.println("---");

        // --- Escenario 2: Ahora el jefe quiere un Excel ---
        // ¡No cambiamos NADA en GestorReportes!
        GeneradorReporte generadorExcel = new ReporteExcel();
        // Simplemente le "inyectamos" una implementación diferente
        gestor = new GestorReportes(generadorExcel); 
        gestor.crearReporteDeVentas(datos);

     

    }
    
}
