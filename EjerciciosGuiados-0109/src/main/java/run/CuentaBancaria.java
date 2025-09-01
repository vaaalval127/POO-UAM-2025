package run;

public class CuentaBancaria {
    String titular;
    double saldo;

    public CuentaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public double depositar(double valor) {
        double depositar = saldo + valor;
        return depositar;
    }

    public double retirar(double valor) {
        double retirar = saldo - valor;
        return retirar;
    }
}
