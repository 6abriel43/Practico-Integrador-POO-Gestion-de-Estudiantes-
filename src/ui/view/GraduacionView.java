package ui.view;

import javax.swing.*;

public class GraduacionView {

    private JPanel panelPrincipal;
    private JPanel panelFormulario;
    private JPanel panelBotones;

    private JComboBox<String> comboAlumno;
    private JComboBox<String> comboCarrera;
    private JButton btnVerificar;
    private JPanel tituloPanel;
    private JLabel iconlabel;

    public GraduacionView() {
        // Constructor vacío la lógica se maneja en el Controlador MVC
    }

    // GETTERS
    public JPanel getPanelPrincipalGraduacion() { return panelPrincipal; }
    public JComboBox<String> getComboAlumno() { return comboAlumno; }
    public JComboBox<String> getComboCarrera() { return comboCarrera; }
    public JButton getBtnVerificar() { return btnVerificar; }
}