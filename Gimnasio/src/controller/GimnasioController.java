package controller;

import model.*;
import java.util.ArrayList;

public class GimnasioController {

    private final Gimnasio gimnasio;

    public GimnasioController(Gimnasio gimnasio) {
        this.gimnasio = gimnasio;
    }

    // MIEMBROS 
    public void agregarMiembro(String nombre, String membresia) {
        gimnasio.agregarMiembro(new Miembro(nombre, membresia));
    }

    // ENTRENADORES
    public void agregarEntrenador(String nombre) {
        gimnasio.agregarEntrenador(new Entrenador(nombre));
    }

    public boolean asignarEntrenador(String nombreMiembro, String nombreEntrenador) {
        Miembro m = buscarMiembroPorNombre(nombreMiembro);
        Entrenador e = buscarEntrenadorPorNombre(nombreEntrenador);
        if (m == null || e == null) {
            return false;
        }

        Entrenador anterior = m.getEntrenador();
        if (anterior != null) {
            anterior.getAlumnos().remove(m);
        }
        e.asignarAlumno(m);
        return true;
    }

    // RUTINAS 
    public void agregarRutina(String nombre, boolean activa) {
        gimnasio.agregarRutina(new Rutina(nombre, activa));
    }

    public boolean asignarRutina(String nombreMiembro, String nombreRutina) {
        Miembro m = buscarMiembroPorNombre(nombreMiembro);
        Rutina r = buscarRutinaPorNombre(nombreRutina);
        if (m == null || r == null) {
            return false;
        }

        Rutina anterior = m.getRutina();
        if (anterior != null) {
            anterior.getPracticantes().remove(m);
        }
        r.asignarMiembro(m);
        return true;
    }

    // BÚSQUEDAS 
    private Miembro buscarMiembroPorNombre(String nombre) {
        for (Miembro m : gimnasio.getMiembros()) {
            if (m.getNombre().equalsIgnoreCase(nombre)) {
                return m;
            }
        }
        return null;
    }

    private Entrenador buscarEntrenadorPorNombre(String nombre) {
        for (Entrenador e : gimnasio.getEntrenadores()) {
            if (e.getNombre().equalsIgnoreCase(nombre)) {
                return e;
            }
        }
        return null;
    }

    private Rutina buscarRutinaPorNombre(String nombre) {
        for (Rutina r : gimnasio.getRutinas()) {
            if (r.getNombre().equalsIgnoreCase(nombre)) {
                return r;
            }
        }
        return null;
    }

    public ArrayList<Miembro> getMiembros() {
        return gimnasio.getMiembros();
    }

    public ArrayList<Entrenador> getEntrenadores() {
        return gimnasio.getEntrenadores();
    }

    public ArrayList<Rutina> getRutinas() {
        return gimnasio.getRutinas();
    }
}
