/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bloque_J;



public class Semaforo {
    public String color;

    public void cambiar() {
        if (color.equals("Rojo")) color = "Verde";
        else if (color.equals("Verde")) color = "Amarillo";
        else color = "Rojo";
    }
}
