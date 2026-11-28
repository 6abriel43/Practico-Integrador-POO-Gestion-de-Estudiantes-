package ui.controller;

import model.Alumno;
import service.SistemaAcademico;
import service.excepcions.AlumnoNoEncontradoException;
import service.excepcions.CarreraNoEncontradaException;
import ui.view.GraduacionView;

import javax.swing.*;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;

public class GraduacionController {

    private GraduacionView vista;
    private SistemaAcademico sistema;

    public GraduacionController(GraduacionView vista, SistemaAcademico sistema) {
        this.vista = vista;
        this.sistema = sistema;
        inicializarEventos();
    }

    private void inicializarEventos() {
        vista.getBtnVerificar().addActionListener(e -> verificarGraduacion());

        vista.getComboAlumno().addPopupMenuListener(new PopupMenuListener() {
            public void popupMenuWillBecomeVisible(PopupMenuEvent e) { cargarAlumnos(); }
            public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {}
            public void popupMenuCanceled(PopupMenuEvent e) {}
        });

        //Al seleccionar el alumno, filtra y carga solo su carrera
        vista.getComboAlumno().addActionListener(e -> cargarCarreraDelAlumno());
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

    private void cargarCarreraDelAlumno() {
        vista.getComboCarrera().removeAllItems();

        if (vista.getComboAlumno().getSelectedIndex() <= 0) {
            vista.getComboCarrera().addItem("Seleccione una carrera...");
            return;
        }

        try {
            String alumnoStr = vista.getComboAlumno().getSelectedItem().toString();
            int legajo = Integer.parseInt(alumnoStr.split(" - ")[0]);
            Alumno alumno = sistema.buscarAlumnoPorLegajo(legajo);

            if (alumno.getCarrera() != null) {
                vista.getComboCarrera().addItem(alumno.getCarrera().getCodigo() + " - " + alumno.getCarrera().getNombre());
            } else {
                vista.getComboCarrera().addItem("No inscripto en ninguna carrera");
            }
        } catch (Exception ex) {

        }
    }

    private void verificarGraduacion() {
        if (vista.getComboAlumno().getSelectedIndex() <= 0) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipalGraduacion(),
                    "Por favor, seleccione un alumno válido.",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (vista.getComboCarrera().getItemCount() == 0 ||
                vista.getComboCarrera().getSelectedItem().toString().equals("No inscripto en ninguna carrera") ||
                vista.getComboCarrera().getSelectedItem().toString().equals("Seleccione una carrera...")) {

            JOptionPane.showMessageDialog(vista.getPanelPrincipalGraduacion(),
                    "El alumno no se encuentra inscripto en ninguna carrera válida para evaluar.",
                    "Sin Carrera", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String alumnoStr = vista.getComboAlumno().getSelectedItem().toString();
            int legajo = Integer.parseInt(alumnoStr.split(" - ")[0]);

            String carreraStr = vista.getComboCarrera().getSelectedItem().toString();
            String codCarrera = carreraStr.split(" - ")[0];

            boolean seGraduo = sistema.alumnoTerminoCarrera(legajo, codCarrera);

            if (seGraduo) {
                JOptionPane.showMessageDialog(vista.getPanelPrincipalGraduacion(),
                        "¡Felicidades! El alumno CUMPLE con todos los requisitos para graduarse en esta carrera.",
                        "Graduación Aprobada", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(vista.getPanelPrincipalGraduacion(),
                        "El alumno AÚN NO CUMPLE con los requisitos (faltan materias obligatorias u optativas).",
                        "Graduación Pendiente", JOptionPane.WARNING_MESSAGE);
            }

        } catch (AlumnoNoEncontradoException | CarreraNoEncontradaException ex) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipalGraduacion(),
                    "Error al verificar: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipalGraduacion(),
                    "Ocurrió un error inesperado: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}