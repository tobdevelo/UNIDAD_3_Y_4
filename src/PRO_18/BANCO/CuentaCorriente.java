package PRO_18.BANCO;
// esta es una clase concreta que implementa la interfaz Transaccionable
public class CuentaCorriente implements Transaccionable, PagadorServicios {
    private String numeroCuenta;
    private double saldo;
//numero de cuenta y saldo son atributos de la clase CuentaCorriente
//aqui numero de cuenta parece que no estaá siendo utilizado pero en un futuro podria ser util para identificar la cuenta
    public CuentaCorriente(String numeroCuenta, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    @Override
    public void realizartranferencia(double monto, String cuentaOrigen, String cuentaDestino) {
        if (saldo >= monto) {
            saldo -= monto;
            System.out.println("Transferencia de " + monto + " realizada de la cuenta " + cuentaOrigen + " a la cuenta " + cuentaDestino);
        } else {
            System.out.println("Saldo insuficiente para realizar la transferencia.");
        }
    }

    @Override
    public void realizarRetiro(String cuenta, double monto) {
        if (saldo >= monto) {
            saldo -= monto;
            System.out.println("Retiro de " + monto + " realizado de la cuenta " + cuenta);
        } else {
            System.out.println("Saldo insuficiente para realizar el retiro.");
        }
    }

    @Override
    public void pagarServicio(String servicio, double monto) {
        if (saldo >= monto) {
            saldo -= monto;
            System.out.println("Pago de " + monto + " realizado para el servicio: " + servicio);
        } else {
            System.out.println("Saldo insuficiente para pagar el servicio.");
        }
    }

    public double getSaldo() {
        return saldo;
    }
}
