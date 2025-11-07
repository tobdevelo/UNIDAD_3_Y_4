package PRO_16.ENVIOMAIL;

public class EnvioPush implements CanalEnvio {
    @Override
    public void enviar(String mensaje) {
        System.out.println("Enviando Push con el mensaje: " + mensaje);
    }
    
}
