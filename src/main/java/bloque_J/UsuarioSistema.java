/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bloque_J;



public class UsuarioSistema {
    public String nombreUsuario;
    public String clave;
    public boolean activo;

    public void activar() {
        activo = true;
    }

    public void desactivar() {
        activo = false;
    }
}