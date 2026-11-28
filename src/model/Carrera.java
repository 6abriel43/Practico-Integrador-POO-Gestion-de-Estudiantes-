package model;

import model.plan.PlanDeEstudios;

public class Carrera{
private String codigo;
private String nombre;
private PlanDeEstudios planEstudios;

public Carrera(String codigo, String nombre, PlanDeEstudios planEstudios) {
    this.codigo = Validaciones.textoObligatorio(codigo, "El código de la carrera");
    this.nombre = Validaciones.textoObligatorio(nombre, "El nombre de la carrera");
    if (planEstudios == null) {
        throw new IllegalArgumentException("La carrera debe tener un plan de estudios.");
    }
    this.planEstudios = planEstudios;
}

public String getCodigo() {
    return codigo;
}

public String getNombre() {
    return nombre;
}

public PlanDeEstudios getPlanDeEstudios() {
    return planEstudios;
}

@Override
public String toString() {
        return codigo + " - " + nombre;
    }

}