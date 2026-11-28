package ui.view;

import javax.swing.*;

public class InscripcionCarreraView {

    private JPanel panelPrincipalCarreraInscripcion;
    private JPanel panelFormulario;
    private JPanel panelBotones;

    private JComboBox<String> comboAlumno;
    private JComboBox<String> comboCarrera;
    private JButton btnInscribir;
    private JPanel tituloPanel;
    private JLabel iconlabel;

    public InscripcionCarreraView() {
    }

    // GETTERS Para que el Controlador acceda a los componentes visuales
    public JPanel getPanelPrincipalCarreraInscripcion() {
        return panelPrincipalCarreraInscripcion;
    }

    public JComboBox<String> getComboAlumno() {
        return comboAlumno;
    }

    public JComboBox<String> getComboCarrera() {
        return comboCarrera;
    }

    public JButton getBtnInscribir() {
        return btnInscribir;
    }
}