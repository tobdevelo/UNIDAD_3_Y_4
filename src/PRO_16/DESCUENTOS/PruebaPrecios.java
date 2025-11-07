package PRO_16.DESCUENTOS;
//Clase de prueba para el calculo de precios con descuento fijo
//utilizando el principio de responsabilidad unica
//utilizando el principio de abierto/cerrado
//este principio establece que las clases deben estar abiertas para su extension
//pero cerradas para su modificacion
//de esta manera se pueden agregar nuevas funcionalidades sin modificar el codigo existente
//lo que reduce el riesgo de introducir errores en el sistema
//en este caso, la clase CalculadoraDePrecios no se modifica
//cuando se agrega un nuevo tipo de descuento, sino que se extiende

public class PruebaPrecios {
    public static void main(String[] args) {
        CalculadoraDePrecios calculadora = new CalculadoraDePrecios();
        
        double precioBase = 200.0;
        
        Descuento descuentoFijo = new DescuentoFijo(30.0);
        
        double precioFinal = calculadora.mostrarPrecioFinal(precioBase, descuentoFijo);
        
        System.out.println("Precio final con descuento fijo: " + precioFinal);
    }
    //Salida esperada: Precio final con descuento fijo: 170.0
}
