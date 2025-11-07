package PRO_16.ENVIOMAIL;

public class EnvioEmail implements CanalEnvio {
    @Override
    public void enviar(String mensaje) {
        System.out.println("Enviando email con el mensaje: " + mensaje);
    }

    
}
