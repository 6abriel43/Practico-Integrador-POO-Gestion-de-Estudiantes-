package ui.controller;

import model.Materia;
import model.condicion.*;
import model.plan.PlanDeEstudios;
import model.plan.PlanDeEstudiosBuilder;
import service.SistemaAcademico;
import ui.view.AltaCarreraPlanView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.HashMap;
import java.util.Map;

public class AltaCarreraPlanController {

    private AltaCarreraPlanView vista;
    private SistemaAcademico sistema;

    public AltaCarreraPlanController(AltaCarreraPlanView vista, SistemaAcademico sistema) {
        this.vista = vista;
        this.sistema = sistema;
        inicializarEventos();
    }

    private void inicializarEventos() {
        vista.getBtnGuardarCarreraPlan().addActionListener(e -> guardarCarreraYPlan());
    }

    private void guardarCarreraYPlan() {
        try {
            String codCarrera = vista.getTxtCodigoCarrera().getText().trim();
            String nombreCarrera = vista.getTxtNombreCarrera().getText().trim();
            String minOptativasStr = vista.getTxtMinOptativas().getText().trim();
            int indexCondicion = vista.getComboCondicionInscripcion().getSelectedIndex();

            if (codCarrera.isEmpty() || nombreCarrera.isEmpty() || minOptativasStr.isEmpty()) {
                JOptionPane.showMessageDialog(vista.getPanelPrincipal(), "Complete los datos de la Carrera.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int minOptativas = Integer.parseInt(minOptativasStr);
            DefaultTableModel modeloTabla = vista.getModelTabla();

            CondicionInscripcion condicion = obtenerCondicionSeleccionada(indexCondicion);
            PlanDeEstudiosBuilder builder = new PlanDeEstudiosBuilder()
                    .conMinimoOptativas(minOptativas)
                    .conCondicionInscripcion(condicion);

            Map<String, Materia> materiasCreadas = new HashMap<>();
            Map<String, String> mapaCorrelativasStr = new HashMap<>();

            for (int i = 0; i < modeloTabla.getRowCount(); i++) {
                String codMateria = modeloTabla.getValueAt(i, 0).toString();
                String nomMateria = modeloTabla.getValueAt(i, 1).toString();
                int cuatrimestre = Integer.parseInt(modeloTabla.getValueAt(i, 2).toString());
                String tipo = modeloTabla.getValueAt(i, 3).toString();
                String promoStr = modeloTabla.getValueAt(i, 4).toString();
                String correlativasStr = modeloTabla.getValueAt(i, 5).toString();

                boolean tienePromocion = promoStr.equalsIgnoreCase("Sí");

                Materia materiaGuardada;
                if (tipo.equalsIgnoreCase("Obligatoria")) {
                    materiaGuardada = builder.agregarMateriaObligatoria(codMateria, nomMateria, cuatrimestre, tienePromocion);
                } else {
                    materiaGuardada = builder.agregarMateriaOptativa(codMateria, nomMateria, cuatrimestre, tienePromocion);
                }

                materiasCreadas.put(codMateria, materiaGuardada);
                if (!correlativasStr.equalsIgnoreCase("Ninguna") && !correlativasStr.isEmpty()) {
                    mapaCorrelativasStr.put(codMateria, correlativasStr);
                }
            }

            for (Map.Entry<String, String> entry : mapaCorrelativasStr.entrySet()) {
                Materia materiaPrincipal = materiasCreadas.get(entry.getKey());
                String[] codigosCorrelativas = entry.getValue().split(",");

                for (String codCorr : codigosCorrelativas) {
                    String codigoLimpio = codCorr.trim();
                    Materia correlativaFisica = materiasCreadas.get(codigoLimpio);

                    if (correlativaFisica == null) {
                        throw new IllegalArgumentException("La materia correlativa '" + codigoLimpio +
                                "' indicada para '" + materiaPrincipal.getCodigo() +
                                "' no existe en este plan de estudios.");
                    }

                    if (codigoLimpio.equalsIgnoreCase(materiaPrincipal.getCodigo())) {
                        throw new IllegalArgumentException("Error de lógica: La materia '" + codigoLimpio +
                                "' no puede ser correlativa de sí misma.");
                    }

                    materiaPrincipal.agregarCorrelativa(correlativaFisica);
                }
            }

            PlanDeEstudios planFinal = builder.build();
            sistema.crearCarreraConPlan(codCarrera, nombreCarrera, planFinal);

            JOptionPane.showMessageDialog(vista.getPanelPrincipal(), "Carrera y Plan guardados con éxito.", "Alta Exitosa", JOptionPane.INFORMATION_MESSAGE);
            limpiarFormularioCompleto();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipal(), "Año y Min. Optativas deben ser numéricos.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista.getPanelPrincipal(), "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private CondicionInscripcion obtenerCondicionSeleccionada(int index) {
        switch (index) {
            case 0: return new CondicionInscripcionA();
            case 1: return new CondicionInscripcionB();
            case 2: return new CondicionInscripcionC();
            case 3: return new CondicionInscripcionD();
            case 4: return new CondicionInscripcionE();
            default: return new CondicionInscripcionA();
        }
    }

    private void limpiarFormularioCompleto() {
        vista.getTxtCodigoCarrera().setText("");
        vista.getTxtNombreCarrera().setText("");
        vista.getTxtMinOptativas().setText("");
        vista.getComboCondicionInscripcion().setSelectedIndex(0);
        vista.getModelTabla().setRowCount(0);
    }
}