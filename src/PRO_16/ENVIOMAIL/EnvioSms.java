package PRO_16.ENVIOMAIL;

public class EnvioSms implements CanalEnvio {
    @Override
    public void enviar(String mensaje) {
        System.out.println("Enviando SMS con el mensaje: " + mensaje);
    }
    
}
