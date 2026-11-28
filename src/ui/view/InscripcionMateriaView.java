package ui.view;

import javax.swing.*;

public class InscripcionMateriaView {

    private JPanel panelPrincipal;
    private JPanel panelFormulario;
    private JPanel panelBotones;
    private JLabel seleccioneAlumnoLabel;
    private JLabel iconlabel;
    private JPanel tituloPanel;
    private JComboBox<String> comboAlumno;
    private JComboBox<String> comboMateria;
    private JSpinner spinnerAnio;
    private JSpinner spinnerCuatrimestre;
    private JButton btnInscribir;
    private JComboBox<String> comboCarrera;
    private JLabel seleccioneCarreraLabel;
    private JLabel seleccioneMateriaLabel;
    private JLabel añoLabel;
    private JLabel cuatrimestreLabel;

    public InscripcionMateriaView() {

    }

    public JPanel getPanelPrincipalMateria() {
        return panelPrincipal;
    }

    public JComboBox<String> getComboAlumno() {
        return comboAlumno;
    }

    public JComboBox<String> getComboMateria() {
        return comboMateria;
    }

    public JComboBox<String> getComboCarrera() {
        return comboCarrera;
    }

    public JSpinner getSpinnerAnio() {
        return spinnerAnio;
    }

    public JSpinner getSpinnerCuatrimestre() {
        return spinnerCuatrimestre;
    }

    public JButton getBtnInscribir() {
        return btnInscribir;
    }
}