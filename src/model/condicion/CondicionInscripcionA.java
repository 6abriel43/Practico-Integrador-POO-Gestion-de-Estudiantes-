package model.condicion;

import model.Alumno;
import model.Materia;
import model.plan.PlanDeEstudios;

//APROBO LAS CURSADAS CORRELATIVAS
public class CondicionInscripcionA implements CondicionInscripcion {

    @Override
    public boolean puedeInscribirse(Alumno alumno, Materia materia, PlanDeEstudios plan, int cuatrimestreActual) {
        for (Materia correlativa:materia.getCorrelativas()){
          if (!alumno.aproboCursada(correlativa)){
              return false;
            }
        }
        return true;
    }
}
