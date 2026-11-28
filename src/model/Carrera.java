package model;

import model.plan.PlanDeEstudios;

public class Carrera{
private String codigo;
private String nombre;
private PlanDeEstudios planEstudios;

public Carrera(String codigo, String nombre, PlanDeEstudios planEstudios) {
    this.codigo = codigo;
    this.nombre = nombre;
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