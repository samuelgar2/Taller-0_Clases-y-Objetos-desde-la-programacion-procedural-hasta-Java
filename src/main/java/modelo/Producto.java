/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Producto {
    public String nombre;
    public double precio;
    public int stock;

    public Producto() {}

    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public void mostrarProducto() {
        System.out.println(nombre + " - $" + precio + " - Stock: " + stock);
    }

    public void vender(int cantidad) {
        stock -= cantidad;
    }

    public void reabastecer(int cantidad) {
        stock += cantidad;
    }

    // Método fábrica
    public static Producto crearProductoBasico(String nombre) {
        return new Producto(nombre, 0, 0);
    }
}
