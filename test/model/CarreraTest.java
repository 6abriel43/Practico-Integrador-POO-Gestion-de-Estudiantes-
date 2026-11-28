package model;

import model.condicion.CondicionInscripcionA;
import model.plan.PlanDeEstudios;
import model.plan.PlanDeEstudiosBuilder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarreraTest {

    @Test
    void rechazaCodigoNombreVaciosYPlanNulo() {
        PlanDeEstudiosBuilder builder = new PlanDeEstudiosBuilder()
                .conCondicionInscripcion(new CondicionInscripcionA());
        builder.agregarMateriaObligatoria("M1", "Materia 1", 1, false);
        PlanDeEstudios plan = builder.build();

        assertThrows(IllegalArgumentException.class, () -> new Carrera("", "Sistemas", plan));
        assertThrows(IllegalArgumentException.class, () -> new Carrera("SIS", "   ", plan));
        assertThrows(IllegalArgumentException.class, () -> new Carrera("SIS", "Sistemas", null));
    }
}