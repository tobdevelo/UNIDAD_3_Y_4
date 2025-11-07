package PRO_12.Error;

public class Futbolista implements Jugador {

    public void patearBalon(){
        System.out.println("El futbolista está pateando el balón.");
    }
    
}
/*No compila porque la clase Futbolista no implementa el método jugar() 
#de la interfaz Jugador.*/