package ui.controller;

import model.Alumno;
import model.Carrera;
import service.SistemaAcademico;
import service.excepcions.AlumnoNoEncontradoException;
import service.excepcions.CarreraNoEncontradaException;
import ui.view.InscripcionCarreraView;

import javax.swing.*;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;

public class InscripcionCarreraController {

    private InscripcionCarreraView vista;
    private SistemaAcademico sistema;

    public InscripcionCarreraController(InscripcionCarreraView vista, SistemaAcademico sistema) {
        this.vista = vista;
        this.sistema = sistema;

        inicializarDatos();
        inicializarEventos();
    }

    private void inicializarDatos() {
        cargarAlumnos();
        cargarCarreras();
    }

    private void inicializarEventos() {
        //Evento principal de inscripción
        vista.getBtnInscribir().addActionListener(e -> inscribirEnCarrera());

        vista.getComboAlumno().addPopupMenuListener(new PopupMenuListener() {
            public void popupMenuWillBecomeVisible(PopupMenuEvent e) { cargarAlumnos(); }
            public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {}
            public void popupMenuCanceled(PopupMenuEvent e) {}
        });

        vista.getComboCarrera().addPopupMenuListener(new PopupMenuListener() {
            public void popupMenuWillBecomeVisible(PopupMenuEvent e) { cargarCarreras(); }
            public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {}
            public void popupMenuCanceled(PopupMenuEvent e) {}
        });
    }

    private void cargarAlumnos() {
        Object seleccionado = vista.getComboAlumno().getSelectedItem();
        vista.getComboAlumno().removeAllItems();
        vista.getComboAlumno().addItem("Seleccione un alumno...");
        for (Alumno a : sistema.listarAlumnos()) {
            vista.getComboAlumno().addItem(a.getLegajo() + " - " + a.getNombreCompleto());
        }
        if (seleccionado != null) vista.getComboAlumno().setSelectedItem(seleccionado);
    }

    private void cargarCarreras() {
        Object seleccionado = vista.getComboCarrera().getSelectedItem();
        vista.getComboCarrera().removeAllItems();
        vista.getComboCarrera().addItem("Seleccione una carrera...");
        for (Carrera c : sistema.listarCarreras()) {
            vista.getComboCarrera().addItem(c.getCodigo() + " - " + c.getNombre());
        }
        if (seleccionado != null) vista.getComboCarrera().setSelectedItem(seleccionado);
    }

    private void inscribirEnCarrera() {
        if (vista.getComboAlumno().getSelectedIndex() <= 0 || vista.getComboCarrera().getSelectedIndex() <= 0) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipalCarreraInscripcion(),
                    "Por favor, seleccione un alumno y una carrera válidos.",
                    "Datos Incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String alumnoStr = vista.getComboAlumno().getSelectedItem().toString();
            int legajo = Integer.parseInt(alumnoStr.split(" - ")[0]);

            String carreraStr = vista.getComboCarrera().getSelectedItem().toString();
            String codCarrera = carreraStr.split(" - ")[0];

            // 1. Obtenemos el alumno desde el Modelo
            Alumno alumno = sistema.buscarAlumnoPorLegajo(legajo);

            // 2. VALIDACIÓN: Impedir múltiples inscripciones
            if (alumno.getCarrera() != null) {
                if (alumno.getCarrera().getCodigo().equals(codCarrera)) {
                    JOptionPane.showMessageDialog(vista.getPanelPrincipalCarreraInscripcion(),
                            "El alumno ya se encuentra inscripto en esta carrera.",
                            "Inscripción Duplicada", JOptionPane.WARNING_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(vista.getPanelPrincipalCarreraInscripcion(),
                            "El alumno ya está inscripto en otra carrera: " + alumno.getCarrera().getNombre(),
                            "Inscripción Inválida", JOptionPane.ERROR_MESSAGE);
                }
                return; // Cortamos la ejecución para no inscribirlo
            }

            // Envío de la orden al Sistema Académico
            sistema.inscribirAlumnoEnCarrera(legajo, codCarrera);
            JOptionPane.showMessageDialog(vista.getPanelPrincipalCarreraInscripcion(),
                    "Inscripción a la carrera completada con éxito.",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);

            //limpieza de los combos tras la inscripción
            vista.getComboAlumno().setSelectedIndex(0);
            vista.getComboCarrera().setSelectedIndex(0);

        } catch (AlumnoNoEncontradoException | CarreraNoEncontradaException ex) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipalCarreraInscripcion(),
                    "Error en la base de datos: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipalCarreraInscripcion(),
                    "Datos inválidos: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipalCarreraInscripcion(),
                    "Ocurrió un error inesperado: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}