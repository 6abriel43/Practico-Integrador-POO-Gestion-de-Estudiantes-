package ui.view;

import javax.swing.*;

public class AltaAlumnoView {

    private JPanel PanelPrincipalAlumno;
    private JPanel CardPanel;
    private JPanel headerPanel;
    private JLabel iconlabel;
    private JPanel bodyPanel;
    private JPanel formPanel;
    private JTextField textField1;
    private JTextField textField2;
    private JTextField textField3;
    private JTextField textField4;
    private JButton crearAlumnoButton;
    private JPanel tituloPanel;

    public AltaAlumnoView() {

    }

    public JPanel getPanelPrincipal() {
        return PanelPrincipalAlumno;
    }


    public JTextField getTextField1() {
        return textField1; // Legajo
    }

    public JTextField getTextField2() {
        return textField2; // DNI
    }

    public JTextField getTextField3() {
        return textField3; // Nombre
    }

    public JTextField getTextField4() {
        return textField4; // Apellido
    }

    public JButton getCrearAlumnoButton() {
        return crearAlumnoButton;
    }
}
