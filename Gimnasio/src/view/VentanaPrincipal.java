package view;

import javax.swing.*;
import java.awt.*;
import controller.GimnasioController;
import model.*;

public class VentanaPrincipal extends JFrame {

    private Gimnasio gimnasio;
    private GimnasioController controller;

    public VentanaPrincipal(Gimnasio gimnasio, GimnasioController controller) {
        this.gimnasio = gimnasio;
        this.controller = controller;

        setTitle("Sistema de Gimnasio");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel botones
        JPanel panelBotones = new JPanel(new GridLayout(0, 3, 10, 10));

        JButton btnAgregarMiembro = new JButton("Agregar Miembro");
        JButton btnListarMiembros = new JButton("Listar Miembros");

        JButton btnAgregarEntrenador = new JButton("Agregar Entrenador");
        JButton btnListarEntrenadores = new JButton("Listar Entrenadores");
        JButton btnAsignarEntrenador = new JButton("Asignar Entrenador a Miembro");

        JButton btnAgregarRutina = new JButton("Agregar Rutina");
        JButton btnListarRutinas = new JButton("Listar Rutinas");
        JButton btnAsignarRutina = new JButton("Asignar Rutina a Miembro");

        JButton btnReportes = new JButton("Ver Reportes");

        panelBotones.add(btnAgregarMiembro);
        panelBotones.add(btnListarMiembros);
        panelBotones.add(btnAgregarEntrenador);
        panelBotones.add(btnListarEntrenadores);
        panelBotones.add(btnAsignarEntrenador);
        panelBotones.add(btnAgregarRutina);
        panelBotones.add(btnListarRutinas);
        panelBotones.add(btnAsignarRutina);
        panelBotones.add(btnReportes);

        add(panelBotones, BorderLayout.CENTER);

        // Agregar miembro
        btnAgregarMiembro.addActionListener(e -> {
            String nombre = JOptionPane.showInputDialog(this, "Nombre del miembro:");
            String membresia = JOptionPane.showInputDialog(this, "Tipo de membresía:");
            if (nombre != null && membresia != null && !nombre.isEmpty() && !membresia.isEmpty()) {
                controller.agregarMiembro(nombre, membresia);
                JOptionPane.showMessageDialog(this, "Miembro agregado correctamente!");
            }
        });

        // Listar miembros
        btnListarMiembros.addActionListener(e -> {
            StringBuilder lista = new StringBuilder("Miembros registrados:\n");
            for (Miembro m : gimnasio.getMiembros()) {
                lista.append("- ").append(m.getNombre())
                        .append(" | Membresía: ").append(m.getMembresia());
                if (m.getEntrenador() != null) {
                    lista.append(" | Entrenador: ").append(m.getEntrenador().getNombre());
                }
                if (m.getRutina() != null) {
                    lista.append(" | Rutina: ").append(m.getRutina().getNombre());
                }
                lista.append("\n");
            }
            JOptionPane.showMessageDialog(this, lista.toString());
        });

        // Agregar entrenador
        btnAgregarEntrenador.addActionListener(e -> {
            String nombre = JOptionPane.showInputDialog(this, "Nombre del entrenador:");
            if (nombre != null && !nombre.isEmpty()) {
                controller.agregarEntrenador(nombre);
                JOptionPane.showMessageDialog(this, "Entrenador agregado correctamente!");
            }
        });

        // Listar entrenadores
        btnListarEntrenadores.addActionListener(e -> {
            StringBuilder lista = new StringBuilder("Entrenadores registrados:\n");
            for (Entrenador en : gimnasio.getEntrenadores()) {
                lista.append("- ").append(en.getNombre())
                        .append(" | Nº alumnos: ").append(en.getAlumnos().size())
                        .append("\n");
            }
            JOptionPane.showMessageDialog(this, lista.toString());
        });

        // Asignar entrenador a miembro
        btnAsignarEntrenador.addActionListener(e -> {
            if (gimnasio.getMiembros().isEmpty() || gimnasio.getEntrenadores().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Debes tener al menos un miembro y un entrenador.");
                return;
            }

            String[] miembros = gimnasio.getMiembros().stream()
                    .map(Miembro::getNombre).toArray(String[]::new);
            String[] entrenadores = gimnasio.getEntrenadores().stream()
                    .map(Entrenador::getNombre).toArray(String[]::new);

            String miembroSel = (String) JOptionPane.showInputDialog(
                    this, "Selecciona un miembro:", "Asignar Entrenador",
                    JOptionPane.QUESTION_MESSAGE, null, miembros, miembros[0]
            );

            String entrenadorSel = (String) JOptionPane.showInputDialog(
                    this, "Selecciona un entrenador:", "Asignar Entrenador",
                    JOptionPane.QUESTION_MESSAGE, null, entrenadores, entrenadores[0]
            );

            if (miembroSel != null && entrenadorSel != null) {
                controller.asignarEntrenador(miembroSel, entrenadorSel);
                JOptionPane.showMessageDialog(this, "Entrenador asignado correctamente!");
            }
        });

        // Agregar rutina
        btnAgregarRutina.addActionListener(e -> {
            String nombre = JOptionPane.showInputDialog(this, "Nombre de la rutina:");
            int activa = JOptionPane.showConfirmDialog(this, "¿Está activa?", "Rutina", JOptionPane.YES_NO_OPTION);
            if (nombre != null && !nombre.isEmpty()) {
                controller.agregarRutina(nombre, activa == JOptionPane.YES_OPTION);
                JOptionPane.showMessageDialog(this, "Rutina agregada correctamente!");
            }
        });

        // Listar rutinas
        btnListarRutinas.addActionListener(e -> {
            StringBuilder lista = new StringBuilder("Rutinas registradas:\n");
            for (Rutina r : gimnasio.getRutinas()) {
                lista.append("- ").append(r.getNombre())
                        .append(" | Activa: ").append(r.isActiva() ? "Sí" : "No")
                        .append(" | Nº practicantes: ").append(r.getPracticantes().size())
                        .append("\n");
            }
            JOptionPane.showMessageDialog(this, lista.toString());
        });

        // Asignar rutina a miembro
        btnAsignarRutina.addActionListener(e -> {
            if (gimnasio.getMiembros().isEmpty() || gimnasio.getRutinas().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Debes tener al menos un miembro y una rutina.");
                return;
            }

            String[] miembros = gimnasio.getMiembros().stream()
                    .map(Miembro::getNombre).toArray(String[]::new);
            String[] rutinas = gimnasio.getRutinas().stream()
                    .map(Rutina::getNombre).toArray(String[]::new);

            String miembroSel = (String) JOptionPane.showInputDialog(
                    this, "Selecciona un miembro:", "Asignar Rutina",
                    JOptionPane.QUESTION_MESSAGE, null, miembros, miembros[0]
            );

            String rutinaSel = (String) JOptionPane.showInputDialog(
                    this, "Selecciona una rutina:", "Asignar Rutina",
                    JOptionPane.QUESTION_MESSAGE, null, rutinas, rutinas[0]
            );

            if (miembroSel != null && rutinaSel != null) {
                controller.asignarRutina(miembroSel, rutinaSel);
                JOptionPane.showMessageDialog(this, "Rutina asignada correctamente!");
            }
        });

        // Reportes
        btnReportes.addActionListener(e -> {
            StringBuilder reporte = new StringBuilder();

            reporte.append("=====Reporte del Gimnasio=====\n\n");

            // Miembros totales
            reporte.append("Total de miembros: ")
                    .append(gimnasio.getMiembros().size())
                    .append("\n");

            // Rutina más practicada
            if (gimnasio.rutinaMasPracticada() != null) {
                reporte.append("Rutina más practicada: ")
                        .append(gimnasio.rutinaMasPracticada().getNombre())
                        .append(" (")
                        .append(gimnasio.rutinaMasPracticada().getPracticantes().size())
                        .append(" practicantes)\n");
            } else {
                reporte.append("Rutina más practicada: No hay rutinas registradas\n");
            }

            // Número de rutinas activas
            reporte.append("Rutinas activas: ")
                    .append(gimnasio.numeroRutinasActivas())
                    .append("\n");

            // Entrenador con más alumnos
            if (gimnasio.entrenadorConMasAlumnos() != null) {
                reporte.append("Entrenador con más alumnos: ")
                        .append(gimnasio.entrenadorConMasAlumnos().getNombre())
                        .append(" (")
                        .append(gimnasio.entrenadorConMasAlumnos().getAlumnos().size())
                        .append(" alumnos)\n");
            } else {
                reporte.append("Entrenador con más alumnos: No hay entrenadores registrados\n");
            }

            // Mostrar en un JTextArea con scroll
            JTextArea area = new JTextArea(reporte.toString());
            area.setEditable(false);
            area.setFont(new Font("Monospaced", Font.PLAIN, 14));
            JScrollPane scroll = new JScrollPane(area);
            scroll.setPreferredSize(new Dimension(450, 250));

            JOptionPane.showMessageDialog(this, scroll, "Reporte del Gimnasio", JOptionPane.INFORMATION_MESSAGE);
        });

    }
}
