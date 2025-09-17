package clases;

import java.util.ArrayList;
import java.util.Random;

public class CuentaBancaria {
    private double saldo;
    private Persona titular;
    private int numeroCuenta;

    private static ArrayList<CuentaBancaria> listaCuentas = new ArrayList<CuentaBancaria>();

public CuentaBancaria(double saldo, Persona titular) {
    this.saldo = saldo;
    this.titular = titular;
    this.numeroCuenta = generarNumeroCuenta();

    listaCuentas.add(this);
}

private int generarNumeroCuenta() {
    Random random = new Random();
    return 100000 + random.nextInt (900000);
}

public double getSaldo() {
    return this.saldo;
}

public Persona getTitular() {
    return this.titular;
}

public int getNumeroCuenta() {
    return this.numeroCuenta;
}  

public void setSaldo(double saldo) {
    this.saldo = saldo;
}

public void setTitular(Persona titular) {
    this.titular = titular;
}

public void depositar(double cantidad) {
    if (cantidad > 0) {
        this.saldo += cantidad;
        System.out.println("Depósito exitoso. Nuevo saldo: " + this.saldo);
    } else {
        System.out.println("Cantidad a depositar debe ser positiva.");
    }
}

public void retirar(double cantidad) {
    if (cantidad > 0 && cantidad <= this.saldo) {
        this.saldo -= cantidad;
        System.out.println("Retiro exitoso. Nuevo saldo: " + this.saldo);
    } else {
        System.out.println("Cantidad a retirar inválida o saldo insuficiente.");
    }
}

public void despliegaInformacion() {
    System.out.println("Número de Cuenta:" + this.numeroCuenta + ", Titular: " + this.titular.getNombre() + ", Saldo: " + this.saldo);
}

public static void imprimeInformacionDeTodasLasCuentas() {
    System.out.println("Información de todas las cuentas bancarias:");
    for (CuentaBancaria cuenta : listaCuentas) {
        cuenta.despliegaInformacion();
    }
}
}


