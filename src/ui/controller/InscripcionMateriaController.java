package ui.controller;

import model.Alumno;
import model.Cursada;
import model.Materia;
import service.SistemaAcademico;
import service.excepcions.InscripcionNoPermitidaException;
import ui.view.InscripcionMateriaView;

import javax.swing.*;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;
import java.util.List;
import java.util.Optional;

public class InscripcionMateriaController {

    private InscripcionMateriaView vista;
    private SistemaAcademico sistema;

    public InscripcionMateriaController(InscripcionMateriaView vista, SistemaAcademico sistema) {
        this.vista = vista;
        this.sistema = sistema;

        vista.getSpinnerAnio().setModel(new SpinnerNumberModel(2026, 2020, 2100, 1));
        vista.getSpinnerCuatrimestre().setModel(new SpinnerNumberModel(1, 1, 2, 1));

        inicializarEventos();
    }

    private void inicializarEventos() {
        vista.getBtnInscribir().addActionListener(e -> inscribirEnMateria());

        vista.getComboAlumno().addPopupMenuListener(new PopupMenuListener() {
            public void popupMenuWillBecomeVisible(PopupMenuEvent e) { cargarAlumnosActualizados(); }
            public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {}
            public void popupMenuCanceled(PopupMenuEvent e) {}
        });

        vista.getComboAlumno().addActionListener(e -> actualizarCarrerasDelAlumno());
        vista.getComboCarrera().addActionListener(e -> actualizarMateriasDisponibles());

        // Si el alumno cambia el cuatrimestre objetivo, se recalculan las materias disponibles
        vista.getSpinnerCuatrimestre().addChangeListener(e -> actualizarMateriasDisponibles());
    }

    private void cargarAlumnosActualizados() {
        Object seleccionado = vista.getComboAlumno().getSelectedItem();
        vista.getComboAlumno().removeAllItems();
        vista.getComboAlumno().addItem("Seleccione un alumno...");
        for (Alumno a : sistema.listarAlumnos()) {
            vista.getComboAlumno().addItem(a.getLegajo() + " - " + a.getNombreCompleto());
        }
        if (seleccionado != null) vista.getComboAlumno().setSelectedItem(seleccionado);
    }

    private void actualizarCarrerasDelAlumno() {
        vista.getComboCarrera().removeAllItems();
        if (vista.getComboAlumno().getSelectedIndex() <= 0) return;

        try {
            int legajo = obtenerLegajoSeleccionado();
            Alumno alumno = sistema.buscarAlumnoPorLegajo(legajo);

            if (alumno.getCarrera() == null) {
                vista.getComboCarrera().addItem("Sin carrera inscrita");
            } else {
                vista.getComboCarrera().addItem(alumno.getCarrera().getCodigo() + " - " + alumno.getCarrera().getNombre());
            }
        } catch (Exception ex) {}
    }

    private void actualizarMateriasDisponibles() {
        vista.getComboMateria().removeAllItems();
        if (vista.getComboCarrera().getSelectedIndex() < 0) return;

        String carreraStr = vista.getComboCarrera().getSelectedItem().toString();
        if (carreraStr.equals("Sin carrera inscrita")) {
            vista.getComboMateria().addItem("No disponible");
            return;
        }

        try {
            int legajo = obtenerLegajoSeleccionado();
            Alumno alumno = sistema.buscarAlumnoPorLegajo(legajo);
            String codCarrera = carreraStr.split(" - ")[0];
            int cuatrimestre = (int) vista.getSpinnerCuatrimestre().getValue();

            // evalúa las correlativas usando el Patrón Strategy
            List<Materia> disponibles = sistema.materiasQuePuedeCursar(legajo, codCarrera);

            boolean hayMaterias = false;

            //filtra para evitar reinscripciones inválidas
            for (Materia m : disponibles) {
                if (puedeVolverAInscribirse(alumno, m)) {
                    vista.getComboMateria().addItem(m.getCodigo() + " - " + m.getNombre());
                    hayMaterias = true;
                }
            }

            if (!hayMaterias) {
                vista.getComboMateria().addItem("No hay materias habilitadas");
            }
        } catch (Exception ex) {}
    }

    //protege los Estados de la Cursada impidiendo anotarse a materias en curso o aprobadas
    private boolean puedeVolverAInscribirse(Alumno alumno, Materia materia) {
        if (alumno.aproboFinal(materia)) {
            return false; // Ya aprobó la materia por completo
        }

        Optional<Cursada> ultimaCursada = alumno.ultimaCursadaDe(materia);
        if (ultimaCursada.isPresent()) {
            String estadoActual = ultimaCursada.get().getEstado().getClass().getSimpleName();

            // Solo se permite la reinscripción si el estado es estrictamente "Cursada Desaprobada"
            if (!estadoActual.equals("EstadoCursadaDesaprobada")) {
                return false; // Está cursando actualmente o solo adeuda rendir el examen final
            }
        }
        return true; // No tiene historial o la recursa
    }

    private void inscribirEnMateria() {
        if (vista.getComboMateria().getItemCount() == 0 || vista.getComboMateria().getSelectedItem().toString().contains("No ")) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipalMateria(), "No hay materias válidas seleccionadas.");
            return;
        }

        try {
            int legajo = obtenerLegajoSeleccionado();
            String codCarrera = vista.getComboCarrera().getSelectedItem().toString().split(" - ")[0];
            String codMateria = vista.getComboMateria().getSelectedItem().toString().split(" - ")[0];
            int anio = (int) vista.getSpinnerAnio().getValue();
            int cuatrimestre = (int) vista.getSpinnerCuatrimestre().getValue();

            sistema.inscribirAlumnoEnMateria(legajo, codCarrera, codMateria, anio, cuatrimestre);
            JOptionPane.showMessageDialog(vista.getPanelPrincipalMateria(), "Inscripción exitosa a " + codMateria + ".");
            actualizarMateriasDisponibles();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipalMateria(), "Error de lectura: " + ex.getMessage(), "Error de Selección", JOptionPane.ERROR_MESSAGE);
        } catch (InscripcionNoPermitidaException ex) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipalMateria(), "Rechazada: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipalMateria(), "Datos inválidos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipalMateria(), "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private int obtenerLegajoSeleccionado() throws NumberFormatException {
        if (vista.getComboAlumno().getSelectedIndex() <= 0) {
            throw new NumberFormatException("No se ha seleccionado un alumno válido.");
        }
        String alumnoStr = vista.getComboAlumno().getSelectedItem().toString();
        return Integer.parseInt(alumnoStr.split(" - ")[0]);
    }
}