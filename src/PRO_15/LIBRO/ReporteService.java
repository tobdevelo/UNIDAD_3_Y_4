package PRO_15.LIBRO;

public class ReporteService {
    
    public void generarInforme(Libro libro){
        System.out.println("El libro se titula: " + libro.getTitulo() + " y su autor es: " + libro.getAutor());
    }

    //esta clase cumple con el principio de responsabilidad unica
    // ya que solo se encarga de generar informes de libros.    
}
