/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author James
 */
import java.util.ArrayList;

public class Entrenador {

    private String nombre;
    private ArrayList<Miembro> alumnos = new ArrayList<>();

    public Entrenador(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Miembro> getAlumnos() {
        return alumnos;
    }

    public void asignarAlumno(Miembro m) {
        alumnos.add(m);
        m.setEntrenador(this);
    }
}
