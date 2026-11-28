package service;

import model.Alumno;
import model.Cursada;
import model.Materia;
import model.condicion.CondicionInscripcionA;
import model.plan.PlanDeEstudios;
import model.plan.PlanDeEstudiosBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import service.excepcions.AlumnoNoEncontradoException;
import service.excepcions.CarreraNoEncontradaException;
import service.excepcions.InscripcionNoPermitidaException;
import service.excepcions.MateriaNoEncontradaException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SistemaAcademicoTest {

    private SistemaAcademicoImplementacion sistema;
    private Materia mat1;
    private Materia mat2;

    @BeforeEach
    void setUp() {
        sistema = new SistemaAcademicoImplementacion();
        PlanDeEstudiosBuilder builder = new PlanDeEstudiosBuilder()
                .conCondicionInscripcion(new CondicionInscripcionA())
                .conMinimoOptativas(0);
        mat1 = builder.agregarMateriaObligatoria("MAT1", "Algebra", 1, true);
        mat2 = builder.agregarMateriaObligatoria("MAT2", "Analisis", 2, false);
        mat2.agregarCorrelativa(mat1);
        PlanDeEstudios plan = builder.build();

        sistema.crearCarreraConPlan("SIS", "Lic. en Sistemas", plan);
        sistema.crearAlumno(100, "40100100", "Gabriel", "Guitian");
    }

    @Test
    void inscribirAlumnoEnCarreraYPrevenirDobleInscripcion() throws Exception {
        PlanDeEstudiosBuilder builder2 = new PlanDeEstudiosBuilder()
                .conCondicionInscripcion(new CondicionInscripcionA());
        builder2.agregarMateriaObligatoria("INF1", "Computacion", 1, false);
        sistema.crearCarreraConPlan("INF", "Ing. Informatica", builder2.build());

        sistema.inscribirAlumnoEnCarrera(100, "SIS");
        Alumno alumno = sistema.buscarAlumnoPorLegajo(100);
        assertEquals("SIS", alumno.getCarrera().getCodigo());

        assertThrows(InscripcionNoPermitidaException.class,
                () -> sistema.inscribirAlumnoEnCarrera(100, "INF"));
    }

    @Test
    void excepcionesCuandoNoExistenEntidades() {
        assertThrows(AlumnoNoEncontradoException.class,
                () -> sistema.buscarAlumnoPorLegajo(999));
        assertThrows(CarreraNoEncontradaException.class,
                () -> sistema.inscribirAlumnoEnCarrera(100, "NO_EXISTE"));
    }

    @Test
    void inscribirEnMateriaRespetaCorrelativasYPermiteGraduacion() throws Exception {
        sistema.inscribirAlumnoEnCarrera(100, "SIS");

        // Solo puede cursar MAT1 inicialmente
        List<Materia> disponibles = sistema.materiasQuePuedeCursar(100, "SIS");
        assertEquals(1, disponibles.size());
        assertEquals("MAT1", disponibles.get(0).getCodigo());

        // No puede anotarse a MAT2 sin cursar MAT1
        assertThrows(InscripcionNoPermitidaException.class,
                () -> sistema.inscribirAlumnoEnMateria(100, "SIS", "MAT2", 2026, 1));

        // Materia inexistente
        assertThrows(MateriaNoEncontradaException.class,
                () -> sistema.inscribirAlumnoEnMateria(100, "SIS", "MAT999", 2026, 1));

        // Inscripcion y promocion de MAT1
        sistema.inscribirAlumnoEnMateria(100, "SIS", "MAT1", 2026, 1);
        Alumno alumno = sistema.buscarAlumnoPorLegajo(100);
        Cursada c1 = alumno.ultimaCursadaDe(mat1).orElseThrow();
        c1.registrarParcialAprobado(9);
        c1.promocionar(9);

        assertFalse(sistema.alumnoTerminoCarrera(100, "SIS"));

        // Ahora puede inscribirse a MAT2 y aprobarla
        sistema.inscribirAlumnoEnMateria(100, "SIS", "MAT2", 2026, 2);
        Cursada c2 = alumno.ultimaCursadaDe(mat2).orElseThrow();
        c2.registrarParcialAprobado(7);
        c2.registrarCursadaAprobada(7);
        c2.registrarFinalAprobado(8);

        assertTrue(sistema.alumnoTerminoCarrera(100, "SIS"));
    }
}
