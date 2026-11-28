package ui.controller;

import model.Alumno;
import model.Cursada;
import model.estado.EstadoCursadaDesaprobada;
import service.SistemaAcademico;
import service.excepcions.AlumnoNoEncontradoException;
import ui.view.GestionCursadaView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class GestionCursadaController {

    private GestionCursadaView vista;
    private SistemaAcademico sistema;
    private Alumno alumnoActual;

    public GestionCursadaController(GestionCursadaView vista, SistemaAcademico sistema) {
        this.vista = vista;
        this.sistema = sistema;
        inicializarEventos();
    }

    private void inicializarEventos() {
        vista.getBtnBuscar().addActionListener(e -> buscarAlumno());
        vista.getBtnCargarNota().addActionListener(e -> cargarNota());
        vista.getMateriasCursando().addActionListener(e -> filtrarEvaluacionesDisponibles());
    }

    private void buscarAlumno() {
        String legajoStr = vista.getTxtLegajo().getText().trim();
        if (legajoStr.isEmpty()) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipalGestionCursada(),
                    "Ingrese un número de legajo.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            int legajo = Integer.parseInt(legajoStr);
            alumnoActual = sistema.buscarAlumnoPorLegajo(legajo);

            vista.getLblNombreAlumno().setText("Alumno: " + alumnoActual.getNombreCompleto() + " (Legajo: " + legajo + ")");
            actualizarInterfazCursadas();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipalGestionCursada(), "El legajo debe ser numérico.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (AlumnoNoEncontradoException ex) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipalGestionCursada(), ex.getMessage(), "Búsqueda fallida", JOptionPane.WARNING_MESSAGE);
            limpiarInterfaz();
        }
    }

    private void actualizarInterfazCursadas() {
        DefaultTableModel modelo = vista.getModelTabla();
        modelo.setRowCount(0);
        vista.getMateriasCursando().removeAllItems();

        if (alumnoActual == null) return;

        List<Cursada> cursadas = alumnoActual.getCursadas();
        for (Cursada c : cursadas) {
            String nombreEstado = c.getEstado().getClass().getSimpleName().replace("Estado", "");

            if (c.tieneFinalAprobado() && !nombreEstado.equals("Promocionada")) {
                nombreEstado = "Materia Aprobada (Final)";
            }

            String nota = (c.getNotaFinal() != null) ? c.getNotaFinal().toString() :
                    (c.getNotaParcial() != null) ? c.getNotaParcial().toString() : "-";

            modelo.addRow(new Object[]{
                    c.getMateria().getCodigo(),
                    c.getMateria().getNombre(),
                    "-",
                    nota,
                    nombreEstado
            });

            boolean materiaCerrada = c.tieneFinalAprobado() ||
                    nombreEstado.equals("Promocionada") ||
                    nombreEstado.equals("CursadaDesaprobada");

            if (!materiaCerrada) {
                vista.getMateriasCursando().addItem(c.getMateria().getCodigo() + " - " + c.getMateria().getNombre());
            }
        }

        if (vista.getMateriasCursando().getItemCount() == 0) {
            vista.getMateriasCursando().addItem("No hay materias activas");
        }
    }

    private void filtrarEvaluacionesDisponibles() {
        vista.getComboInstancia().removeAllItems();
        if (vista.getMateriasCursando().getItemCount() == 0 || alumnoActual == null) return;

        String seleccion = vista.getMateriasCursando().getSelectedItem().toString();
        if (seleccion.equals("No hay materias activas")) return;

        String codMateria = seleccion.split(" - ")[0];

        //Obtener la cursada más reciente
        Cursada cursada = alumnoActual.getCursadas().stream()
                .filter(c -> c.getMateria().getCodigo().equals(codMateria))
                .reduce((first, second) -> second)
                .orElse(null);

        if (cursada != null) {
            String nombreEstado = cursada.getEstado().getClass().getSimpleName();
            if (nombreEstado.equals("EstadoInscripto") || nombreEstado.equals("EstadoParcialDesaprobado")) {
                vista.getComboInstancia().addItem("Parcial / Recuperatorio");
            } else if (nombreEstado.equals("EstadoParcialAprobado")) {
                vista.getComboInstancia().addItem("Cierre de Cursada");
            } else if (nombreEstado.equals("EstadoCursadaAprobada")) {
                vista.getComboInstancia().addItem("Examen Final");
            }
        }
    }

    private void cargarNota() {
        if (alumnoActual == null || vista.getMateriasCursando().getSelectedItem().toString().contains("No hay")) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipalGestionCursada(), "No hay alumno o materias válidas.");
            return;
        }

        if (vista.getComboInstancia().getSelectedItem() == null) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipalGestionCursada(),
                    "No hay instancias de evaluación habilitadas para el estado actual de esta materia.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int nota = Integer.parseInt(vista.getTxtNota().getText().trim());
            if (nota < 1 || nota > 10) {
                JOptionPane.showMessageDialog(vista.getPanelPrincipalGestionCursada(), "La nota debe estar entre 1 y 10.");
                return;
            }

            String codMateria = vista.getMateriasCursando().getSelectedItem().toString().split(" - ")[0];
            String instancia = vista.getComboInstancia().getSelectedItem().toString();

            // cursada correcta al registrar la nota
            Cursada cursadaTarget = alumnoActual.getCursadas().stream()
                    .filter(c -> c.getMateria().getCodigo().equals(codMateria))
                    .reduce((first, second) -> second)
                    .orElse(null);

            if (cursadaTarget != null) {
                aplicarNotaLogica(cursadaTarget, instancia, nota);
                actualizarInterfazCursadas();
                vista.getTxtNota().setText("");
                JOptionPane.showMessageDialog(vista.getPanelPrincipalGestionCursada(), "Estado actualizado exitosamente.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipalGestionCursada(), "La nota debe ser un número entero.");
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipalGestionCursada(), "TRANSICIÓN INVÁLIDA: " + ex.getMessage(), "Error de Regla", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void aplicarNotaLogica(Cursada cursada, String instancia, int nota) {
        if (instancia.equals("Parcial / Recuperatorio")) {
            if (nota >= 4) {
                cursada.registrarParcialAprobado(nota);
            } else {
                //El estado sabrá si es la primera vez o si es el recuperatorio fallido
                cursada.registrarParcialDesaprobado(nota);
            }
        } else if (instancia.equals("Cierre de Cursada")) {
            if (nota >= 7 && cursada.getMateria().tienePromocion()) {
                cursada.promocionar(nota);
            } else if (nota >= 4) {
                cursada.registrarCursadaAprobada(nota);
            } else {
                //Delega al estado la transición a CursadaDesaprobada
                cursada.registrarCursadaDesaprobada(nota);
            }
        } else if (instancia.equals("Examen Final")) {
            if (nota >= 4) {
                cursada.registrarFinalAprobado(nota);
            } else {
                cursada.registrarFinalDesaprobado(nota);
            }
        }
    }

    private void limpiarInterfaz() {
        alumnoActual = null;
        vista.getModelTabla().setRowCount(0);
        vista.getMateriasCursando().removeAllItems();
        vista.getComboInstancia().removeAllItems();
        vista.getLblNombreAlumno().setText("Alumno: No seleccionado");
    }
}