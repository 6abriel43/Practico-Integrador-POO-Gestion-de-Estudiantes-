package ui.view;

import model.Materia;
import model.TipoMateria;
import model.condicion.CondicionInscripcionA;
import model.condicion.CondicionInscripcionB;
import model.plan.PlanDeEstudios;
import model.plan.PlanDeEstudiosBuilder;
import service.SistemaAcademicoImplementacion; // Ajusta este import según tu modelo

import javax.swing.*;

public class AppUi {
    public static void main(String[] args) {

        SistemaAcademicoImplementacion sistema = new SistemaAcademicoImplementacion();
        cargarDatosDemo(sistema);

        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame(sistema);
            frame.setVisible(true);
        });
    }

    private static void cargarDatosDemo(SistemaAcademicoImplementacion sistema) {
        // --- 2 Alumnos Estáticos ---
        sistema.crearAlumno(1001, "30111222", "Gabriel", "Guitian");
        sistema.crearAlumno(1002, "31222333", "Ana", "Perez");

        // --- Carrera 1: Lic. en Sistemas ---
        PlanDeEstudiosBuilder builderSistemas = new PlanDeEstudiosBuilder()
                .conMinimoOptativas(1)
                .conCondicionInscripcion(new CondicionInscripcionA());

        // Como devuelven "Materia", los llamamos por separado para no romper la cadena
        builderSistemas.agregarMateriaObligatoria("LIS101", "Programación Orientada a Objetos", 1, true);
        builderSistemas.agregarMateriaObligatoria("LIS102", "Bases de Datos", 2, true);
        builderSistemas.agregarMateriaOptativa("LIS103", "Seguridad Informática", 3, false);

        PlanDeEstudios planSistemas = builderSistemas.build();
        sistema.crearCarreraConPlan("LIS", "Licenciatura en Sistemas", planSistemas);

        // --- Carrera 2: Ing. en Informática ---
        PlanDeEstudiosBuilder builderInformatica = new PlanDeEstudiosBuilder()
                .conMinimoOptativas(2)
                .conCondicionInscripcion(new CondicionInscripcionB());

        builderInformatica.agregarMateriaObligatoria("INF101", "Algoritmos", 1, true);
        builderInformatica.agregarMateriaObligatoria("INF102", "Estructura de Datos", 2, true);
        builderInformatica.agregarMateriaOptativa("INF103", "Inteligencia Artificial", 3, true);
        builderInformatica.agregarMateriaOptativa("INF104", "Redes Neuronales", 4, false);

        PlanDeEstudios planInformatica = builderInformatica.build();
        sistema.crearCarreraConPlan("INF", "Ingeniería en Informática", planInformatica);

        //ACA NO AÑADI CORRELATIVAS PERO TRANQUILAMENTE CAPTURANDO UNA MATERIA
        //Y HACIENDO ESA MATERIA.agregarCorrelativa(variable) se enlazah
        try {
            sistema.inscribirAlumnoEnCarrera(1001, "LIS");
            System.out.println("Inscripción de prueba exitosa.");
        } catch (Exception e) {
            System.err.println("Error al inscribir en la demo: " + e.getMessage());
        }
    }
}