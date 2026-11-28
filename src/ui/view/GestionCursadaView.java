package ui.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class GestionCursadaView {

    private JPanel panelPrincipal;
    private JPanel tituloPanel;
    private JLabel iconlabel;
    private JPanel panelBusqueda;
    private JPanel panelTabla;
    private JPanel panelCalificacion;

    private JTextField txtLegajo;
    private JButton btnBuscar;
    private JLabel lblNombreAlumno;

    private JTable tablaCursadas;
    private DefaultTableModel modelTabla;

    private JComboBox<String> materiasCursando;
    private JComboBox<String> comboInstancia;
    private JTextField txtNota;
    private JButton btnCargarNota;

    public GestionCursadaView() {
        configurarTabla();
        configurarCombos();
    }

    private void configurarTabla() {
        String[] columnas = {"Código Materia", "Materia", "Última Evaluación", "Nota", "Estado de Cursada"};
        modelTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        if (tablaCursadas != null) {
            tablaCursadas.setModel(modelTabla);
            tablaCursadas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        }
    }

    private void configurarCombos() {
        if (comboInstancia != null) {
            comboInstancia.removeAllItems();
            comboInstancia.addItem("Parcial / Recuperatorio");
            comboInstancia.addItem("Cierre de Cursada");
            comboInstancia.addItem("Examen Final");
        }
    }

    // --- GETTERS ---
    public JPanel getPanelPrincipalGestionCursada() { return panelPrincipal; }
    public JTextField getTxtLegajo() { return txtLegajo; }
    public JButton getBtnBuscar() { return btnBuscar; }
    public JLabel getLblNombreAlumno() { return lblNombreAlumno; }
    public JTable getTablaCursadas() { return tablaCursadas; }
    public JComboBox<String> getMateriasCursando() { return materiasCursando; }
    public JComboBox<String> getComboInstancia() { return comboInstancia; }
    public JTextField getTxtNota() { return txtNota; }
    public JButton getBtnCargarNota() { return btnCargarNota; }
    public DefaultTableModel getModelTabla() { return modelTabla; }
}