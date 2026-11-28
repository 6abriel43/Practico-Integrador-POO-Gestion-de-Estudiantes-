package model.condicion;

import model.Alumno;
import model.Materia;
import model.plan.PlanDeEstudios;

public interface CondicionInscripcion{
    boolean puedeInscribirse(Alumno alumno, Materia materia, PlanDeEstudios plan, int cuatrimestreActual);
}
