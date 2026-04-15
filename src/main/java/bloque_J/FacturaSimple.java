/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bloque_J;



public class FacturaSimple {
    public String numero;
    public String cliente;
    public double valor;

    public double aplicarDescuento() {
        return valor * 0.9;
    }
}