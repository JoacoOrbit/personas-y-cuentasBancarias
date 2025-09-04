import clases.CuentaBancaria;
import clases.Persona;

public class Application {
    public static void main(String args[]){

        Persona persona1 = new Persona("john smith", 26);
        Persona persona2 = new Persona("alex mercer", 24);
        Persona persona3 = new Persona("monkey d luffy", 21);

        CuentaBancaria cliente1 = new CuentaBancaria(20000, "pedro delgado");
        CuentaBancaria cliente2 = new CuentaBancaria(120000, "juan manriquez");
        CuentaBancaria cliente3 = new CuentaBancaria(50000, "diego perez");

        cliente1.depositar(300000);
        cliente2.retirar(200000);
        cliente2.retirar(120000);
        cliente3.depositar(5000);
        cliente3.retirar(25000);

        cliente1.despliegaInformacion();
        cliente2.despliegaInformacion();
        cliente3.despliegaInformacion();

        CuentaBancaria.despliegaInformacionDeTodasLasCuentas();
    }
}
