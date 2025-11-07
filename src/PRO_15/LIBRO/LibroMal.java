package PRO_15.LIBRO;

public class LibroMal {
    private String titulo;
    private String autor;
    public LibroMal(){
        this.titulo = "Desconocido";
        this.autor = "Desconocido";         
    }
    public LibroMal(String titulo, String autor){
        this.titulo = titulo;
        this.autor = autor;         
    }
 
    // getters y setters se usan para acceder a los atributos privados
    public String getAutor() {
        return autor;
    }
    public String getTitulo() {
        return titulo;
    }
    
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    // generar informe no se cumple el principio de responsabilidad unica
    // este metodo deberia estar en otra clase
    public void generarInforme(){
        System.out.println("El libro se titula: " + this.titulo + " y su autor es: " + this.autor);
    }

    //persinstencia , no se cumple el principio de responsabilidad unica
    // este metodo deberia estar en otra clase
    public void guardarEnArchivo(){
        //codigo para guardar en archivo
    }
}
