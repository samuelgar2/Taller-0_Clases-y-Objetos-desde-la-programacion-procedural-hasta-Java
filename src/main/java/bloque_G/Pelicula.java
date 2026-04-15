/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bloque_G;


public class Pelicula {
    public String nombre;
    public String genero;
    public int minutos;

    public void mostrarFicha() {
        System.out.println(nombre + " - " + genero + " - " + minutos + " min");
    }
}