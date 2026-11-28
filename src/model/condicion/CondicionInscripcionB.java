package model.condicion;

import model.Alumno;
import model.Materia;
import model.plan.PlanDeEstudios;

//APROBO LOS FINALES DE LAS CORRELATIVAS
public class CondicionInscripcionB implements CondicionInscripcion{
    @Override
    public boolean puedeInscribirse(Alumno alumno, Materia materia, PlanDeEstudios plan, int cuatrimestreActual) {
        for (Materia correlativa:materia.getCorrelativas()){
           if (!alumno.aproboFinal(correlativa)) {
              return false;
            }
        }
        return true;
    }
}
