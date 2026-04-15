/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bloque_G;


public class Ventilador {
    public String marca;
    public int velocidad;
    public boolean encendido;

    public void encender() {
        encendido = true;
    }

    public void apagar() {
        encendido = false;
    }

    public void subirVelocidad() {
        velocidad++;
    }
}
