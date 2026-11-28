package ui.controller;

import model.Alumno;
import model.Validaciones;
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

            Validaciones.soloDigitos(legajoStr, 1, 4, "El legajo");
            Validaciones.soloDigitos(dni, 7, 8, "El DNI");
            Validaciones.soloLetrasEspacios(nombre, "El nombre");
            Validaciones.soloLetrasEspacios(apellido, "El apellido");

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
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipal(), ex.getMessage(), "Datos inválidos", JOptionPane.ERROR_MESSAGE);
        }
    }
}