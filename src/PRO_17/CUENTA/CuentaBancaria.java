package PRO_17.CUENTA;

public class CuentaBancaria {
protected double saldo;

    public CuentaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito exitoso. Nuevo saldo: " + saldo);
        } else {
            System.out.println("Cantidad de depósito inválida.");
        }
    }
// Aplico el principio de sustitución de Liskov
// ya que cualquier subclase de CuentaBancaria
// puede ser utilizada en lugar de CuentaBancaria
// sin alterar el comportamiento esperado.
public CuentaBancaria() {
    }

    public void retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            System.out.println("Retiro exitoso. Nuevo saldo: " + saldo);
        } else {
            System.out.println("Cantidad de retiro inválida o fondos insuficientes.");
        }
    }

    public double getSaldo() {
        return saldo;
    }
}
