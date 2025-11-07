package PRO_17.CUENTA;

public class PruebaCuenta {
    public static void main(String[] args) {
    CajeroAutomatico cajero = new CajeroAutomatico();

    CuentaBancaria cuentaComun = new CuentaBancaria(100);
    CuentaBancaria cuentaAhorro = new CuentaAhorros(100); // Sustitución

//Retiro en cuenta común
    cajero.realizarRetiro(cuentaComun, 50); // Saldo 50

// Retiro en cuenta de ahorros (Sustitución LSP)
// El cajero no sabe que es una cuenta de ahorros,
// pero el método funciona y aplica la comisión (50 + 5).
    cajero.realizarRetiro(cuentaAhorro, 50); // Saldo 45
 }
    
}
