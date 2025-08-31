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

public class Rutina {

    private String nombre;
    private boolean activa;
    private ArrayList<Miembro> practicantes = new ArrayList<>();

    public Rutina(String nombre, boolean activa) {
        this.nombre = nombre;
        this.activa = activa;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isActiva() {
        return activa;
    }

    public ArrayList<Miembro> getPracticantes() {
        return practicantes;
    }

    public void asignarMiembro(Miembro m) {
        practicantes.add(m);
        m.setRutina(this);
    }
}
