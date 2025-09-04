package clases;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;

public class CuentaBancaria {
    private double saldo;
    private String titular;
    private final int numeroCuenta;
    private static ArrayList<CuentaBancaria> listaDeCuentasBancarias = new ArrayList<>();

    //para generar numeros y validar que no esten repetidos
    private static HashSet<Integer> listaNumerosCuentas = new HashSet<>();
    private static final Random random = new Random();

    public CuentaBancaria(double saldo, String titular){
        this.saldo = saldo;
        this.titular = titular;
        this.numeroCuenta = CuentaBancaria.generaNumero();
        CuentaBancaria.listaDeCuentasBancarias.add(this);
    }

    //getters y setters
    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }
    
    //creo que numero de cuenta no deberia tener setter
    public int getNumeroCuenta() {
        return numeroCuenta;
    }
    
    //metodos
    private static int generaNumero(){
        int numeroGenerado;

        do {
            numeroGenerado = random.nextInt(100000, 999999 + 1);
        } while (CuentaBancaria.listaNumerosCuentas.contains(numeroGenerado));
        
        CuentaBancaria.listaNumerosCuentas.add(numeroGenerado);
        return numeroGenerado;
    }

    public void depositar(double monto){
        this.saldo += monto;
    }

    public void retirar(double monto){
        if (monto <= this.saldo) {
            this.saldo -= monto;
        } else {
            System.out.println("no hay suficiente saldo\nSaldo actual: " + this.saldo);
        }
    }

    public void despliegaInformacion(){
        System.out.println("titular: " + this.titular);
        System.out.println("numero de cuenta: " + this.numeroCuenta);
        System.out.println("saldo: " + this.saldo);
    }

    public static void despliegaInformacionDeTodasLasCuentas(){
        for(int i = 0; i < listaDeCuentasBancarias.size(); i++){
            System.out.println("\n");
            listaDeCuentasBancarias.get(i).despliegaInformacion();
        }
    }
    
}
