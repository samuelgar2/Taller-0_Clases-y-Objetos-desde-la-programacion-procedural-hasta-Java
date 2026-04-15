/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bloque_J;


public class Reserva {
    public String nombreCliente;
    public String fecha;
    public boolean activa;

    public void confirmar() {
        activa = true;
    }

    public void cancelar() {
        activa = false;
    }
}