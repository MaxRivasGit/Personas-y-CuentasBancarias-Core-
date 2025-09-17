import clases.CuentaBancaria;
import clases.Persona;

public class Aplicacion {
    public static void main(String args[]) {
        Persona p1 = new Persona ("Raul",26);
        Persona p2 = new Persona ("Ana",30);
        Persona p3 = new Persona ("Carlos",28);

        CuentaBancaria c1 = new CuentaBancaria(189000, p1);
        CuentaBancaria c2 = new CuentaBancaria(250000, p2);
        CuentaBancaria c3 = new CuentaBancaria(300000, p3);

        c1.depositar(35000);
        c2.retirar(50000);
        c3.retirar(400000); 

        c1.despliegaInformacion();
        c2.despliegaInformacion();
        c3.despliegaInformacion();

        CuentaBancaria.imprimeInformacionDeTodasLasCuentas();
    }
}
