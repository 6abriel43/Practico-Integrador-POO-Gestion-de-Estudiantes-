package ui.controller;

import model.Alumno;
import service.SistemaAcademico;
import ui.view.AltaAlumnoView;
import javax.swing.*;

public class AltaAlumnoController {

    private AltaAlumnoView vista;
    private SistemaAcademico sistema;

    public AltaAlumnoController(AltaAlumnoView vista, SistemaAcademico sistema) {
        this.vista = vista;
        this.sistema = sistema;
        inicializarEventos();
    }

    private void inicializarEventos() {
        vista.getCrearAlumnoButton().addActionListener(e -> registrarAlumno());
    }

    private void registrarAlumno() {
        try {
            String legajoStr = vista.getTextField1().getText().trim();
            String dni = vista.getTextField2().getText().trim();
            String nombre = vista.getTextField3().getText().trim();
            String apellido = vista.getTextField4().getText().trim();

            if (legajoStr.isEmpty() || dni.isEmpty() || nombre.isEmpty() || apellido.isEmpty()) {
                JOptionPane.showMessageDialog(vista.getPanelPrincipal(), "Complete todos los campos.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Validación de Legajo (Máximo 4 dígitos)
            if (!legajoStr.matches("\\d{1,4}")) {
                JOptionPane.showMessageDialog(vista.getPanelPrincipal(), "El legajo debe ser numérico y de máximo 4 dígitos.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            // Validación de DNI (máximo 8 dígitos)
            if (!dni.matches("\\d{1,8}")) {
                JOptionPane.showMessageDialog(vista.getPanelPrincipal(), "El DNI debe ser numérico y de máximo 8 dígitos.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int legajo = Integer.parseInt(legajoStr);

            //Validación 2: Duplicados
            for (Alumno a : sistema.listarAlumnos()) {
                if (a.getLegajo() == legajo) {
                    JOptionPane.showMessageDialog(vista.getPanelPrincipal(), "El Legajo " + legajo + " ya existe.", "Duplicado", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (a.getDni().equals(dni)) {
                    JOptionPane.showMessageDialog(vista.getPanelPrincipal(), "El DNI " + dni + " ya está registrado.", "Duplicado", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            sistema.crearAlumno(legajo, dni, nombre, apellido);
            JOptionPane.showMessageDialog(vista.getPanelPrincipal(), "Alumno registrado con éxito.");

            vista.getTextField1().setText("");
            vista.getTextField2().setText("");
            vista.getTextField3().setText("");
            vista.getTextField4().setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipal(), "El legajo debe ser numérico.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}