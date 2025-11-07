package PRO_16.ENVIOMAIL;
// PruebaEnvio.java
// Clase para probar el envío de mensajes por diferentes canales
// utilizando la interfaz CanalEnvio.
// No necesita modificaciones al agregar nuevos canales.
//aplicamos el principio de abierto/cerrado.
//
public class PruebaEnvio {
    public static void main(String[] args) {
        CanalEnvio envioEmail = new EnvioEmail();
        CanalEnvio envioSms = new EnvioSms();
        CanalEnvio envioPush = new EnvioPush();
        String alerta = "Sistema caído";
        envioEmail.enviar(alerta);
        envioSms.enviar(alerta);
        envioPush.enviar(alerta);
    }
    
}
