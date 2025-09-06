public class CuentaBancaria {
    private double saldo;

    public CuentaBancaria() {
        this.saldo = 0.0;
    }

    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito exitoso: $" + cantidad);
        } else {
            System.out.println("Error: La cantidad a depositar debe ser mayor que 0.");
        }
    }

    public void retirar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("Error: La cantidad a retirar debe ser mayor que 0.");
        } else if (cantidad > saldo) {
            System.out.println("Error: Fondos insuficientes. Saldo disponible: $" + saldo);
        } else {
            saldo -= cantidad;
            System.out.println("Retiro exitoso: $" + cantidad);
        }
    }

    public double getSaldo() {
        return saldo;
    }
}
