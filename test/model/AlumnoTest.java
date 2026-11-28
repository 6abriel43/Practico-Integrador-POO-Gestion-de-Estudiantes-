package model;

import model.condicion.CondicionInscripcionA;
import model.plan.PlanDeEstudios;
import model.plan.PlanDeEstudiosBuilder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AlumnoTest {

    @Test
    void crearAlumnoYConsultarDatosBasicos() {
        Alumno alumno = new Alumno(1001, "40123456", "Juan", "Perez");

        assertEquals(1001, alumno.getLegajo());
        assertEquals("40123456", alumno.getDni());
        assertEquals("Juan", alumno.getNombre());
        assertEquals("Perez", alumno.getApellido());
        assertEquals("Juan Perez", alumno.getNombreCompleto());
        assertEquals("1001 - Juan Perez", alumno.toString());
        assertNull(alumno.getCarrera());
        assertTrue(alumno.getCursadas().isEmpty());
    }

    @Test
    void ultimaCursadaYAprobacionesTomanLaInscripcionMasReciente() {
        Alumno alumno = new Alumno(1002, "40999888", "Ana", "Gomez");
        Materia materia = new Materia("MAT1", "Matematica I", 1, TipoMateria.OBLIGATORIA, false);

        Cursada primera = new Cursada(alumno, materia, 2025, 1);
        primera.registrarParcialAprobado(6);
        primera.registrarCursadaDesaprobada(2);
        assertFalse(alumno.aproboCursada(materia));

        Cursada segunda = new Cursada(alumno, materia, 2026, 1);
        segunda.registrarParcialAprobado(8);
        segunda.registrarCursadaAprobada(8);

        assertEquals(segunda, alumno.ultimaCursadaDe(materia).orElseThrow());
        assertTrue(alumno.aproboCursada(materia));
        assertFalse(alumno.aproboFinal(materia));

        segunda.registrarFinalAprobado(9);
        assertTrue(alumno.aproboFinal(materia));
    }

    @Test
    void asignarCarreraAlAlumno() {
        Alumno alumno = new Alumno(1003, "41222333", "Luis", "Diaz");
        PlanDeEstudiosBuilder builder = new PlanDeEstudiosBuilder()
                .conCondicionInscripcion(new CondicionInscripcionA())
                .conMinimoOptativas(0);
        builder.agregarMateriaObligatoria("PRG1", "Programacion I", 1, true);
        PlanDeEstudios plan = builder.build();

        Carrera carrera = new Carrera("SIS", "Lic. en Sistemas", plan);
        alumno.setCarrera(carrera);

        assertEquals(carrera, alumno.getCarrera());
    }

    @Test
    void validacionesDelAlumnoRechazanDatosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> new Alumno(0, "40123456", "Juan", "Perez"));
        assertThrows(IllegalArgumentException.class, () -> new Alumno(-5, "40123456", "Juan", "Perez"));
        assertThrows(IllegalArgumentException.class, () -> new Alumno(1, "123", "Juan", "Perez"));
        assertThrows(IllegalArgumentException.class, () -> new Alumno(1, "4012345A", "Juan", "Perez"));
        assertThrows(IllegalArgumentException.class, () -> new Alumno(1, "123456789", "Juan", "Perez"));
        assertThrows(IllegalArgumentException.class, () -> new Alumno(1, "40123456", "   ", "Perez"));
        assertThrows(IllegalArgumentException.class, () -> new Alumno(1, "40123456", "Juan", ""));
    }
}
