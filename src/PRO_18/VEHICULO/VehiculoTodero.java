package PRO_18.VEHICULO;

public interface VehiculoTodero {
    void cargarMercancias();
    void conducir();
    //Estos metodos representan las acciones que un vehiculo todero puede realizar
    //pero vemos que cargar mercancias no es una accion que todos los vehiculos puedan hacer
    //por ejemplo, un coche no puede cargar mercancias
    // por lo tanto, esta interfaz viola el principio de segregacion de interfaces
    // ya que no todas las clases que implementen esta interfaz necesitaran implementar todos los metodos definidos aqui.
    //deberia dividirse en interfaces mas pequeñas y específicas .
    
}
