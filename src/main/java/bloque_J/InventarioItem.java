/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bloque_J;



public class InventarioItem {
    public String nombre;
    public int cantidad;
    public double precioUnitario;

    public double valorTotal() {
        return cantidad * precioUnitario;
    }
}
