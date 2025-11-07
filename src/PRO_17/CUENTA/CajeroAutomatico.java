package PRO_17.CUENTA;

public class CajeroAutomatico {
    // Este método espera el "Padre"
    public void realizarRetiro(CuentaBancaria cuenta, double monto) {
        // No importa si la cuenta es "Bancaria" o "Ahorros",
        // el cajero solo llama a retirar() y el programa funciona.
        System.out.println("Intentando retirar $" + monto + "...");
        cuenta.retirar(monto);
    }
}
// Aplico el principio de sustitución de Liskov
// ya que CajeroAutomatico puede trabajar con cualquier subclase de CuentaBancaria
// sin alterar el comportamiento esperado.
