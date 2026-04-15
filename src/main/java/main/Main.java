/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import modelo.*;

public class Main {
    public static void main(String[] args) {

        // Estudiante
        Estudiante est = new Estudiante("Juan", "001", 2);
        est.mostrarInfo();
        est.cambiarSemestre(3);

        // Vehículo
        Vehiculo v = new Vehiculo();
        v.marca = "Toyota";
        v.modelo = "Corolla";
        v.velocidadActual = 20;
        v.acelerar();
        v.mostrarEstado();

        // Producto
        Producto p = new Producto("Laptop", 2000, 5);
        p.vender(1);
        p.mostrarProducto();

        // Cuenta bancaria
        CuentaBancaria c = new CuentaBancaria("123", "Pedro", 1000);
        c.consignar(500);
        c.retirar(200);
        c.mostrarCuenta();

        // Mascota
        Mascota m = new Mascota();
        m.nombre = "Firulais";
        m.especie = "Perro";
        m.edad = 2;
        m.cumplirAnios();
        m.mostrarMascota();

        // Libro
        Libro l1 = new Libro("Rayuela", "Cortázar", 600);
        Libro l2 = new Libro(l1); // copia
        l2.mostrarInfo();

        // Lámpara
        Lampara lam = new Lampara();
        lam.marca = "Philips";
        lam.encender();
        lam.mostrarEstado();
    }
}
