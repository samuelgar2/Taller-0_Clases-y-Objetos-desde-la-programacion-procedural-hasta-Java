/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bloque_G;


public class Cancion {
    public String titulo;
    public String artista;
    public double duracion;

    public void mostrarInfo() {
        System.out.println(titulo + " - " + artista + " (" + duracion + " min)");
    }
}