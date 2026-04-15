/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bloque_J;

/**
 *
 * @author stive
 */
public class NotaAcademica {
    public String asignatura;
    public double n1, n2, n3;

    public double definitiva() {
        return (n1 + n2 + n3) / 3;
    }
}
