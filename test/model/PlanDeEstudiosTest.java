package model;

import model.condicion.CondicionInscripcionA;
import model.plan.PlanDeEstudios;
import model.plan.PlanDeEstudiosBuilder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlanDeEstudiosTest {

    @Test
    void builderValidaReglasDeConstruccion() {
        PlanDeEstudiosBuilder sinCondicion = new PlanDeEstudiosBuilder();
        sinCondicion.agregarMateriaObligatoria("M1", "Materia 1", 1, false);
        assertThrows(IllegalStateException.class, sinCondicion::build);

        PlanDeEstudiosBuilder sinMaterias = new PlanDeEstudiosBuilder()
                .conCondicionInscripcion(new CondicionInscripcionA());
        assertThrows(IllegalStateException.class, sinMaterias::build);

        PlanDeEstudiosBuilder optativasInsuficientes = new PlanDeEstudiosBuilder()
                .conCondicionInscripcion(new CondicionInscripcionA())
                .conMinimoOptativas(2);
        optativasInsuficientes.agregarMateriaObligatoria("M1", "Materia 1", 1, false);
        optativasInsuficientes.agregarMateriaOptativa("O1", "Optativa 1", 2, true);
        assertThrows(IllegalStateException.class, optativasInsuficientes::build);
    }

    @Test
    void verificarGraduacionExigeTodasObligatoriasYMinimoOptativas() {
        PlanDeEstudiosBuilder builder = new PlanDeEstudiosBuilder()
                .conCondicionInscripcion(new CondicionInscripcionA())
                .conMinimoOptativas(1);
        Materia ob1 = builder.agregarMateriaObligatoria("OB1", "Algoritmos", 1, true);
        Materia op1 = builder.agregarMateriaOptativa("OP1", "Taller Web", 2, true);
        builder.agregarMateriaOptativa("OP2", "Cloud", 2, true);

        PlanDeEstudios plan = builder.build();
        Alumno alumno = new Alumno(1, "40111222", "Maria", "Lopez");

        assertFalse(plan.puedeGraduarse(alumno));

        // Aprueba obligatoria por promocion, pero aun falta 1 optativa
        Cursada cOb1 = new Cursada(alumno, ob1, 2026, 1);
        cOb1.registrarParcialAprobado(9);
        cOb1.promocionar(9);
        assertFalse(plan.puedeGraduarse(alumno));

        // Aprueba 1 optativa por final
        Cursada cOp1 = new Cursada(alumno, op1, 2026, 2);
        cOp1.registrarParcialAprobado(7);
        cOp1.registrarCursadaAprobada(7);
        cOp1.registrarFinalAprobado(8);

        assertTrue(plan.puedeGraduarse(alumno));
    }

    @Test
    void builderRechazaMinimoOptativasNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> new PlanDeEstudiosBuilder().conMinimoOptativas(-1));
    }
}
