package model.plan;

import model.Alumno;
import model.Materia;
import model.condicion.CondicionInscripcion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class PlanDeEstudios {
    private List<Materia> materias;
    private int minimoOptativas;
    private CondicionInscripcion condicionInscripcion;

    PlanDeEstudios(List<Materia> materias, int minimoOptativas, CondicionInscripcion condicionInscripcion) {
        this.materias = new ArrayList<>(materias);
        this.minimoOptativas = minimoOptativas;
        this.condicionInscripcion = condicionInscripcion;
    }

    public List<Materia> getMaterias() {
        return Collections.unmodifiableList(materias);
    }

    public int getMinimoOptativas() {
        return minimoOptativas;
    }

    public CondicionInscripcion getCondicionInscripcion() {
        return condicionInscripcion;
    }

    public List<Materia> getMateriasObligatorias() {
        return materias.stream()
                .filter(Materia::esObligatoria).collect(Collectors.toList());
    }

    public List<Materia> getMateriasOptativas() {
        return materias.stream()
                .filter(Materia::esOptativa).collect(Collectors.toList());
    }

    public boolean esObligatoria(Materia materia) {
        return materia.esObligatoria();
    }

    public boolean esOptativa(Materia materia) {
        return materia.esOptativa();
    }

    public List<Materia> materiasQuePuedeCursar(Alumno alumno) {
        return materias.stream()
                .filter(m -> puedeInscribirseEnMateria(alumno, m)).collect(Collectors.toList());
    }

    private boolean puedeInscribirseEnMateria(Alumno alumno, Materia materia) {
        return condicionInscripcion.puedeInscribirse(alumno, materia, this, materia.getCuatrimestre());
    }

    public boolean puedeGraduarse(Alumno alumno) {
        boolean obligatoriasOk = getMateriasObligatorias().stream().allMatch(alumno::aproboFinal);
        if (!obligatoriasOk) {
            return false;
        }
        long optativasAprobadas = getMateriasOptativas().stream().filter(alumno::aproboFinal).count();
        return optativasAprobadas >= minimoOptativas;
    }

    public List<Materia> materiasDeCuatrimestresPrevios(int cuatrimestreActual, int cantidad) {
        return materias.stream()
                .filter(m -> m.getCuatrimestre() < cuatrimestreActual)
                .filter(m -> m.getCuatrimestre() >= cuatrimestreActual - cantidad)
                .collect(Collectors.toList());
    }

    public boolean alumnoAproboFinalDeTodas(Alumno alumno, List<Materia> materias) {
        return materias.stream().allMatch(alumno::aproboFinal);
    }
}