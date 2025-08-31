/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author James
 */
public class Miembro {

    private String nombre;
    private String membresia;
    private Entrenador entrenador;
    private Rutina rutina;

    public Miembro(String nombre, String membresia) {
        this.nombre = nombre;
        this.membresia = membresia;
    }

    public String getNombre() {
        return nombre;
    }

    public String getMembresia() {
        return membresia;
    }

    public Entrenador getEntrenador() {
        return entrenador;
    }

    public Rutina getRutina() {
        return rutina;
    }

    public void setEntrenador(Entrenador entrenador) {
        this.entrenador = entrenador;
    }

    public void setRutina(Rutina rutina) {
        this.rutina = rutina;
    }
}
