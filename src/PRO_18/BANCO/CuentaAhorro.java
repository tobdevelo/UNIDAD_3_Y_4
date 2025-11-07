package PRO_18.BANCO;

public class CuentaAhorro implements Transaccionable{
    @Override
    public void realizartranferencia(double monto, String cuentaOrigen, String cuentaDestino) {
        System.out.println("Transferencia de " + monto + " realizada desde la cuenta " + cuentaOrigen + " a la cuenta " + cuentaDestino + " en CuentaAhorro.");
    }

    @Override
    public void realizarRetiro(String numeroCuenta, double monto) {
        System.out.println("Retiro de " + monto + " realizado de la cuenta " + numeroCuenta + " en CuentaAhorro.");
    }
}
