/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bloque_J;


public class Avion {
    public String aerolinea;
    public String destino;
    public int pasajeros;

    public void abordar(int cantidad) {
        pasajeros += cantidad;
    }
}