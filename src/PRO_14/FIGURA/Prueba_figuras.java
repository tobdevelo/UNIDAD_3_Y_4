package PRO_14.FIGURA;

public class Prueba_figuras {
    public static void main(String[] args) {
    Figura miCirculo = new Circulo(12);
    Figura miRectangulo = new Rectangulo(15,12);
    
    System.out.println(" --------- Demostración de polimorfismo ------");

        miCirculo.calcularArea();
        miRectangulo.calcularArea();
    }
    
}

/*Crear una Jerarquía (Herencia): Primero, definimos una clase base general,
 como Figura o Persona.
Sobrescribir Métodos (Overriding): Luego, creamos las clases derivadas (Circulo, Rectangulo) 
que heredaban de Figura. En estas clases hijas, usamos la anotación @Override para proporcionar
 una implementación específica y diferente del método calcularArea().
Invocar Polimórficamente: Finalmente, en la clase Main (la clase de prueba), demostramos 
el polimorfismo. Declaramos las variables usando el tipo de la clase base, pero las
 inicializamos usando los constructores de las clases derivadas.
Ejemplo clave: Figura miFigura = new Circulo();
Al hacer miFigura.calcularArea(), se llamó al método de Circulo.
4. El "Mundo Real": Atributos y Constructores
Aunque los ejemplos iniciales eran sencillos, en una aplicación real (como la que mejoramos) 
las clases no solo tienen métodos, sino también atributos (datos, como radio o base).
Añadimos atributos a Circulo y Rectangulo (ej. private double radio).
Añadimos constructores para que, al crear un objeto (new Circulo(5.0)), 
se pudieran inicializar esos atributos obligatoriamente.
Esto hizo que el método @Override calcularArea() fuera mucho más útil, ya que ahora podía usar 
los atributos únicos de cada objeto para realizar cálculos reales.
5. ¿Qué No se puede hacer? (Uso Incorrecto)
El taller también nos enseñó los límites del polimorfismo. En el Ejercicio 3,
 demostramos un error de compilación clave:
Si tenemos nuestra variable Figura miFigura = new Perro().
Y la clase Perro tiene un método único que Figura no tiene (como perro.traerPalo()).
No podemos llamar a miFigura.traerPalo().
¿Por qué? Porque el compilador solo mira la "etiqueta" de la variable (que es Figura),
 y la clase Figura no conoce ese método.
6. Conclusión
El polimorfismo es una herramienta poderosa para crear código flexible, 
reutilizable y extensible. Nos permite escribir programas que pueden manejar diferentes
tipos de objetos de manera uniforme, facilitando el mantenimiento y la adición de nuevas
funcionalidades en el futuro.*/
  
