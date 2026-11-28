package ui.view;

import service.SistemaAcademico;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private SistemaAcademico sistema;
    private JPanel panel1;
    private JPanel panelNavegacion;
    private JPanel panelContenido;

    private JButton btnAltaAlumno;
    private JButton btnAltaCarreraPlan;
    private JButton btnInscripcionCarrera;
    private JButton btnInscripcionMateria;
    private JButton btnGestionCursada;
    private JButton btnGraduacion;
    private JPanel tabInicio;
    private JPanel tabAltaAlumno;
    private JPanel tabInscripcionCarrera;
    private JPanel tabGraduacion;
    private JPanel tabAltaCarreraPlan;
    private JPanel tabInscripcionMateria;
    private JPanel tabGestionCursada;
    private JLabel lblLogoCentral;
    private CardLayout cardLayout;

    public MainFrame(SistemaAcademico sistema) {
        this.sistema = sistema;

        setContentPane(panel1);

        try {
            ImageIcon imagenFondo = new ImageIcon(getClass().getResource("/resources/fondoPoo.png"));
            lblLogoCentral.setIcon(imagenFondo);
            lblLogoCentral.setHorizontalAlignment(SwingConstants.CENTER);
        } catch (Exception e) {
            System.out.println("No se pudo cargar la imagen de inicio.");
        }

        setTitle("Sistema Académico - TP Integrador 2025");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        cardLayout = (CardLayout) panelContenido.getLayout();
        inyectarSubVistas();
        configurarNavegacion();

        //Mostramos la tarjeta de bienvenida al arrancar
        cardLayout.show(panelContenido, "cardInicio");
    }

    private void inyectarSubVistas() {
        // VISTA 1: Alta Alumno
        AltaAlumnoView v1 = new AltaAlumnoView();
        new ui.controller.AltaAlumnoController(v1, sistema);
        tabAltaAlumno.setLayout(new BorderLayout());
        tabAltaAlumno.add(v1.getPanelPrincipal(), BorderLayout.CENTER);

        // VISTA 2: Alta Carrera y Plan
        AltaCarreraPlanView v2 = new AltaCarreraPlanView();
        new ui.controller.AltaCarreraPlanController(v2, sistema);
        tabAltaCarreraPlan.setLayout(new BorderLayout());
        tabAltaCarreraPlan.add(v2.getPanelPrincipal(), BorderLayout.CENTER);

        // VISTA 3: Inscripción a Carrera
        InscripcionCarreraView v3 = new InscripcionCarreraView();
        new ui.controller.InscripcionCarreraController(v3, sistema);
        tabInscripcionCarrera.setLayout(new BorderLayout());
        tabInscripcionCarrera.add(v3.getPanelPrincipalCarreraInscripcion(), BorderLayout.CENTER);

        // VISTA 4: Inscripción a Materia
        InscripcionMateriaView v4 = new InscripcionMateriaView();
        new ui.controller.InscripcionMateriaController(v4, sistema);
        tabInscripcionMateria.setLayout(new BorderLayout());
        tabInscripcionMateria.add(v4.getPanelPrincipalMateria(), BorderLayout.CENTER);

        // VISTA 5: Graduación
        GraduacionView v5 = new GraduacionView();
        new ui.controller.GraduacionController(v5, sistema);
        tabGraduacion.setLayout(new BorderLayout());
        tabGraduacion.add(v5.getPanelPrincipalGraduacion(), BorderLayout.CENTER);

        // VISTA 6: Gestión Cursada
        GestionCursadaView v6 = new GestionCursadaView();
        new ui.controller.GestionCursadaController(v6, sistema);
        tabGestionCursada.setLayout(new BorderLayout());
        tabGestionCursada.add(v6.getPanelPrincipalGestionCursada(), BorderLayout.CENTER);
    }

    private void configurarNavegacion() {
        btnAltaAlumno.addActionListener(e -> cardLayout.show(panelContenido, "cardAltaAlumno"));
        btnAltaCarreraPlan.addActionListener(e -> cardLayout.show(panelContenido, "cardAltaCarreraPlan"));
        btnInscripcionCarrera.addActionListener(e -> cardLayout.show(panelContenido, "cardInscripcionCarrera"));
        btnInscripcionMateria.addActionListener(e -> cardLayout.show(panelContenido, "cardInscripcionMateria"));
        btnGestionCursada.addActionListener(e -> cardLayout.show(panelContenido, "cardGestionCursada"));
        btnGraduacion.addActionListener(e -> cardLayout.show(panelContenido, "cardGraduacion"));
    }

    private void createUIComponents() {
        // TODO: place custom component creation code here
    }
}