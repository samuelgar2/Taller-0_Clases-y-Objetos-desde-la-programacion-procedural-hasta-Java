/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package modelo;

public class Estudiante {
    public String nombre;
    public String codigo;
    public int semestre;

    public Estudiante() {}

    public Estudiante(String nombre, String codigo, int semestre) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.semestre = semestre;
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Código: " + codigo);
        System.out.println("Semestre: " + semestre);
    }

    public void cambiarSemestre(int nuevoSemestre) {
        semestre = nuevoSemestre;
    }
}
