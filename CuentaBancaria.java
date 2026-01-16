import java.io.StringReader;

public class CuentaBancaria {
    // ATRIBUTOS
    private String titular;
    private String numCuenta;
    private double saldo;

    // CONSTRUCTORES
    // El saldo siempre estará inicialmente a 0.
     CuentaBancaria(String titular,String numCuenta, double saldo) {
        this.titular=titular;
        this.numCuenta = generarnumCuenta();
        this.saldo = 0;
    }

    private CuentaBancaria(){

    }
    // METODOS
    // INGRESAR
   public void ingresar(double cantidad){
        if (cantidad>0){
            saldo+=cantidad;
        } else{
            System.out.println("Saldo insuficiente");
        }
    }
    // RETIRAR
    void retirar(double cantidad){
        // Si la cantidad es negativa
        if (cantidad<=0){
            System.out.println("La cantidad debe de ser positiva");
        // Si el saldo es insuficiente a la cantidad que se retira
        } else if (cantidad>saldo){
            System.out.println("Saldo insuficiente");
        } else {
            saldo-=cantidad;
        }
    }
    // NUMERO DE CUENTA
    // Numero de 12 dígitos generado de manera random
    private String generarnumCuenta(){
        String num = "";
        for (int i = 0; i < 12; i++) {
            num += (int)(Math.random() * 10);
        }
        return num;
    }
    // RESULT FINAL
    // Imprime los datos finales
    public void imprimirDatos() {
        System.out.println("Titular: " + titular);
        System.out.println("Número de cuenta: " + numCuenta);
        System.out.println("Saldo: " + saldo + "€");
    }

    // GETTERS Y SETTERS
    public String getNumCuenta() {
        return numCuenta;
    }

    public void setNumCuenta(String numCuenta) {
        this.numCuenta = numCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}
