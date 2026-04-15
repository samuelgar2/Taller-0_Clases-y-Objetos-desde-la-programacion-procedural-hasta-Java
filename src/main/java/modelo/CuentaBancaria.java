/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class CuentaBancaria {
    public String numero;
    public String titular;
    public double saldo;

    public CuentaBancaria(String numero, String titular, double saldo) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
    }

    public void mostrarCuenta() {
        System.out.println(numero + " - " + titular + " - Saldo: " + saldo);
    }

    public void consignar(double valor) {
        saldo += valor;
    }

    public void retirar(double valor) {
        if (saldo >= valor) {
            saldo -= valor;
        }
    }
}
