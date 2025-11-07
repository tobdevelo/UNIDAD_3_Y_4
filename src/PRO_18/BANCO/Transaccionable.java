package PRO_18.BANCO;

public interface Transaccionable {
    void realizartranferencia(double monto, String cuentaOrigen, String cuentaDestino);
    void realizarRetiro( String numeroCuenta, double monto);
}
