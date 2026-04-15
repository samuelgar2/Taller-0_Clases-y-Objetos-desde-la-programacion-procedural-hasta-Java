/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Mascota {
    public String nombre;
    public String especie;
    public int edad;

    public void mostrarMascota() {
        System.out.println(nombre + " - " + especie + " - Edad: " + edad);
    }

    public void cumplirAnios() {
        edad++;
    }
}
