package ui.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AltaCarreraPlanView {

    private JPanel panelPrincipal;
    private JPanel panelFormularios;
    private JPanel panelCarrera;
    private JPanel panelMateria;
    private JPanel panelTabla;
    private JPanel panelAccion;
    private JPanel tituloPanel;
    private JLabel iconlabel;

    // --- CAMPOS DE FORMULARIO ---
    private JTextField txtCodigoCarrera;
    private JTextField txtNombreCarrera;
    private JTextField txtAnioVigencia;
    private JTextField txtMinOptativas;
    private JComboBox<String> comboCondicionInscripcion;

    private JTextField txtCodigoMateria;
    private JTextField txtNombreMateria;
    private JTextField txtCuatrimestre;
    private JComboBox<String> comboTipoMateria;
    private JComboBox<String> comboPromocionable;
    private JTextField txtCorrelativas;
    private JButton btnAgregarMateria;

    private JTable tablaMaterias;
    private DefaultTableModel modelTabla;
    private JButton btnGuardarCarreraPlan;

    public AltaCarreraPlanView() {
        configurarTabla();
        configurarCombos();

        if (btnAgregarMateria != null) {
            btnAgregarMateria.addActionListener(e -> agregarMateriaATabla());
        }
    }

    private void configurarTabla() {
        String[] columnas = {"Código", "Nombre Materia", "Cuatrimestre", "Tipo", "Promocionable", "Correlativas"};
        modelTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        if (tablaMaterias != null) {
            tablaMaterias.setModel(modelTabla);
        }
    }

    private void configurarCombos() {
        if (comboCondicionInscripcion != null) {
            comboCondicionInscripcion.removeAllItems();
            comboCondicionInscripcion.addItem("Condición A (Cursadas de correlativas)");
            comboCondicionInscripcion.addItem("Condición B (Finales de correlativas)");
            comboCondicionInscripcion.addItem("Condición C (Cursadas corr. + Finales 5 cuat. previos)");
            comboCondicionInscripcion.addItem("Condición D (Cursadas corr. + Finales 3 cuat. previos)");
            comboCondicionInscripcion.addItem("Condición E (Finales corr. + Finales 3 cuat. previos)");
        }

        if (comboTipoMateria != null) {
            comboTipoMateria.removeAllItems();
            comboTipoMateria.addItem("Obligatoria");
            comboTipoMateria.addItem("Optativa");
        }

        // Configuración del nuevo combo promocionable
        if (comboPromocionable != null) {
            comboPromocionable.removeAllItems();
            comboPromocionable.addItem("Sí");
            comboPromocionable.addItem("No");
        }
    }

    private void agregarMateriaATabla() {
        String cod = txtCodigoMateria.getText().trim();
        String nom = txtNombreMateria.getText().trim();
        String cuat = txtCuatrimestre.getText().trim();
        String tipo = comboTipoMateria.getSelectedItem() != null ? comboTipoMateria.getSelectedItem().toString() : "Obligatoria";
        String promo = comboPromocionable.getSelectedItem() != null ? comboPromocionable.getSelectedItem().toString() : "Sí";
        String corr = txtCorrelativas.getText().trim();

        //Verificación de campos vacíos
        if (cod.isEmpty() || nom.isEmpty()) {
            JOptionPane.showMessageDialog(panelPrincipal,
                    "Por favor ingrese al menos el código y nombre de la materia.",
                    "Datos Incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int cuatrimestre = 1;
        if (!cuat.isEmpty()) {
            try {
                cuatrimestre = Integer.parseInt(cuat);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panelPrincipal,
                        "El cuatrimestre debe ser un número entero mayor o igual a 1.",
                        "Cuatrimestre Inválido", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (cuatrimestre < 1) {
                JOptionPane.showMessageDialog(panelPrincipal,
                        "El cuatrimestre debe ser un número entero mayor o igual a 1.",
                        "Cuatrimestre Inválido", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }


        for (int i = 0; i < modelTabla.getRowCount(); i++) {
            if (modelTabla.getValueAt(i, 0).toString().equalsIgnoreCase(cod)) {
                JOptionPane.showMessageDialog(panelPrincipal,
                        "La materia con código " + cod + " ya está en el plan temporal.",
                        "Materia Duplicada", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }


        modelTabla.addRow(new Object[]{cod, nom, cuatrimestre, tipo, promo, corr.isEmpty() ? "Ninguna" : corr});

        // 4. Limpieza de los campos para la siguiente materia
        txtCodigoMateria.setText("");
        txtNombreMateria.setText("");
        txtCuatrimestre.setText("");
        txtCorrelativas.setText("");
    }

    // --- GETTERS ---
    public JPanel getPanelPrincipal() { return panelPrincipal; }
    public JTextField getTxtCodigoCarrera() { return txtCodigoCarrera; }
    public JTextField getTxtNombreCarrera() { return txtNombreCarrera; }
    public JTextField getTxtAnioVigencia() { return txtAnioVigencia; }
    public JTextField getTxtMinOptativas() { return txtMinOptativas; }
    public JComboBox<String> getComboCondicionInscripcion() { return comboCondicionInscripcion; }
    public JButton getBtnGuardarCarreraPlan() { return btnGuardarCarreraPlan; }
    public DefaultTableModel getModelTabla() { return modelTabla; }
}