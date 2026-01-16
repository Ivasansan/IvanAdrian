public class MainCuentaBancaria {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria("Ivan","a",0);

        cuenta.ingresar(1000);
        cuenta.retirar(2000); // debe fallar
        cuenta.retirar(500);

        System.out.println("Saldo final: " + cuenta.getSaldo() + "€");
    }
}
