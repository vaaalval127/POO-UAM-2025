package run;

public class Ejercicio4 {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria("Valeira", 10000);
        System.out.println(cuenta.depositar(300));
        System.out.println(cuenta.retirar(500));
    }
}
