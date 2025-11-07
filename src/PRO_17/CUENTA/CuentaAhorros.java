package PRO_17.CUENTA;

public class CuentaAhorros extends CuentaBancaria {
    private double comisionPorRetiro = 5; // Comisión específica de esta cuenta

    public CuentaAhorros(double saldoInicial) {
        super(saldoInicial);
    }

    // Sobrescribimos 'retirar' PERO respetando el contrato del padre.
    // El método sigue intentando sacar dinero.
    @Override
    public void retirar(double monto) {
        double montoTotal = monto + comisionPorRetiro; // Comportamiento extendido

        // La lógica (precondición) es la misma: debe haber fondos suficientes.
        if (monto > 0 && this.saldo >= montoTotal) {
            this.saldo -= montoTotal;
            System.out.println("Retiro de Ahorros exitoso (comisión aplicada). Saldo: " + this.saldo);
        } else {
            System.out.println("Fondos insuficientes (incluyendo comisión) o monto inválido.");
        }
    }

    // Aplico el principio de sustitución de Liskov
    // ya que CuentaAhorros es una subclase de CuentaBancaria   
    // y puede ser utilizada en cualquier lugar donde se espere una CuentaBancaria.

    // VIOLACIÓN DE LSP (Qué NO hacer):
    // @Override
    // public void retirar(double monto) {
    //     // Esto viola LSP porque el padre no lanza excepciones al retirar.
    //     // Un método que usa CuentaBancaria no espera este error.
    //     throw new UnsupportedOperationException("Retiros no permitidos en esta cuenta.");
    // }

}
