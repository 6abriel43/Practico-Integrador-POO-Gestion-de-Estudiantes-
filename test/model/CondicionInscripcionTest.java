package model;

import model.condicion.*;
import model.plan.PlanDeEstudios;
import model.plan.PlanDeEstudiosBuilder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CondicionInscripcionTest {

    @Test
    void condicionAExigeSoloCursadaDeCorrelativas() {
        PlanDeEstudiosBuilder builder = new PlanDeEstudiosBuilder()
                .conCondicionInscripcion(new CondicionInscripcionA());
        Materia m1 = builder.agregarMateriaObligatoria("M1", "Intro", 1, false);
        Materia m2 = builder.agregarMateriaObligatoria("M2", "Avanzada", 2, false);
        m2.agregarCorrelativa(m1);
        PlanDeEstudios plan = builder.build();

        Alumno alumno = new Alumno(1, "40111111", "Sofia", "Mendez");
        assertFalse(plan.getCondicionInscripcion().puedeInscribirse(alumno, m2, plan, 2));

        Cursada c1 = new Cursada(alumno, m1, 2026, 1);
        c1.registrarParcialAprobado(6);
        c1.registrarCursadaAprobada(6);

        assertTrue(plan.getCondicionInscripcion().puedeInscribirse(alumno, m2, plan, 2));
    }

    @Test
    void condicionBExigeFinalDeCorrelativas() {
        PlanDeEstudiosBuilder builder = new PlanDeEstudiosBuilder()
                .conCondicionInscripcion(new CondicionInscripcionB());
        Materia m1 = builder.agregarMateriaObligatoria("M1", "Intro", 1, false);
        Materia m2 = builder.agregarMateriaObligatoria("M2", "Avanzada", 2, false);
        m2.agregarCorrelativa(m1);
        PlanDeEstudios plan = builder.build();

        Alumno alumno = new Alumno(2, "40222222", "Lucas", "Vera");
        Cursada c1 = new Cursada(alumno, m1, 2026, 1);
        c1.registrarParcialAprobado(6);
        c1.registrarCursadaAprobada(6);

        assertFalse(plan.getCondicionInscripcion().puedeInscribirse(alumno, m2, plan, 2));

        c1.registrarFinalAprobado(7);
        assertTrue(plan.getCondicionInscripcion().puedeInscribirse(alumno, m2, plan, 2));
    }

    @Test
    void condicionDExigeCorrelativasYFinalesDe3CuatrimestresPrevios() {
        PlanDeEstudiosBuilder builder = new PlanDeEstudiosBuilder()
                .conCondicionInscripcion(new CondicionInscripcionD());
        Materia m1 = builder.agregarMateriaObligatoria("M1", "Primero", 1, false);
        Materia m2 = builder.agregarMateriaObligatoria("M2", "Segundo", 2, false);
        Materia m4 = builder.agregarMateriaObligatoria("M4", "Cuarto", 4, false);
        m4.agregarCorrelativa(m2);
        PlanDeEstudios plan = builder.build();

        Alumno alumno = new Alumno(3, "40333333", "Elena", "Paz");

        // Aprueba cursada de m2 (correlativa) pero NO final de m1 (cuatrimestre previo)
        Cursada c2 = new Cursada(alumno, m2, 2026, 2);
        c2.registrarParcialAprobado(7);
        c2.registrarCursadaAprobada(7);
        assertFalse(plan.getCondicionInscripcion().puedeInscribirse(alumno, m4, plan, 4));

        // Aprueba finales de m1 y m2
        Cursada c1 = new Cursada(alumno, m1, 2026, 1);
        c1.registrarParcialAprobado(7);
        c1.registrarCursadaAprobada(7);
        c1.registrarFinalAprobado(8);
        c2.registrarFinalAprobado(8);

        assertTrue(plan.getCondicionInscripcion().puedeInscribirse(alumno, m4, plan, 4));
    }
}
