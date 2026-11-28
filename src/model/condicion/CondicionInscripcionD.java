package model.condicion;

import model.Alumno;
import model.Materia;
import model.plan.PlanDeEstudios;

import java.util.List;

//aprobó las cursadas de las correlativas y los finales de todas las materias de 3 cuatrimestres previos
//al que se quiere anotar.
public class CondicionInscripcionD implements CondicionInscripcion{
    @Override
    public boolean puedeInscribirse(Alumno alumno, Materia materia,
                                    PlanDeEstudios plan, int cuatrimestreActual){
        for(Materia correlativa : materia.getCorrelativas()){
           if (!alumno.aproboCursada(correlativa)){
               return false;
            }
        }
        //finales de todas las materias de 3 cuatrimestres previos
        List<Materia> previas = plan.materiasDeCuatrimestresPrevios(cuatrimestreActual, 3);

        return plan.alumnoAproboFinalDeTodas(alumno,previas);
    }
}
