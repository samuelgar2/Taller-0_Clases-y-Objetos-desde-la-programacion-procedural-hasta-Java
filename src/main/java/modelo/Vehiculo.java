/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Vehiculo {
    public String marca;
    public String modelo;
    public int velocidadActual;

    public void mostrarEstado() {
        System.out.println(marca + " " + modelo + " - Velocidad: " + velocidadActual);
    }

    public void acelerar() {
        velocidadActual += 10;
    }

    public void frenar() {
        if (velocidadActual >= 10) {
            velocidadActual -= 10;
        }
    }
}