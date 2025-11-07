package PRO_16.ENVIOMAIL;

// Esta clase (antes "Mensajero") ahora gestiona los envíos.
// No necesita ser modificada para agregar nuevos canales.
public class GestorMensajeria {


    public void enviarMensaje(CanalEnvio canal, String mensaje) {
        // El gestor solo sabe que el "canal" puede "enviar".
        canal.enviar(mensaje);
    }
    
}