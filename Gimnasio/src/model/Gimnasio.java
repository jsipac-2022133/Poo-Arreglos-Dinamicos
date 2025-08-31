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

public class Gimnasio {

    private ArrayList<Miembro> miembros = new ArrayList<>();
    private ArrayList<Entrenador> entrenadores = new ArrayList<>();
    private ArrayList<Rutina> rutinas = new ArrayList<>();

    public ArrayList<Miembro> getMiembros() {
        return miembros;
    }

    public ArrayList<Entrenador> getEntrenadores() {
        return entrenadores;
    }

    public ArrayList<Rutina> getRutinas() {
        return rutinas;
    }

    public void agregarMiembro(Miembro m) {
        miembros.add(m);
    }

    public void agregarEntrenador(Entrenador e) {
        entrenadores.add(e);
    }

    public void agregarRutina(Rutina r) {
        rutinas.add(r);
    }

    public Rutina rutinaMasPracticada() {
        Rutina max = null;
        for (Rutina r : rutinas) {
            if (max == null || r.getPracticantes().size() > max.getPracticantes().size()) {
                max = r;
            }
        }
        return max;
    }

    public int numeroRutinasActivas() {
        int count = 0;
        for (Rutina r : rutinas) {
            if (r.isActiva()) {
                count++;
            }
        }
        return count;
    }

    public Entrenador entrenadorConMasAlumnos() {
        Entrenador max = null;
        for (Entrenador e : entrenadores) {
            if (max == null || e.getAlumnos().size() > max.getAlumnos().size()) {
                max = e;
            }
        }
        return max;
    }
}
