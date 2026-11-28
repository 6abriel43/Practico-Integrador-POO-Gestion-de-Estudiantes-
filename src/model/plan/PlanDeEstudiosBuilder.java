package model.plan;

import model.Materia;
import model.TipoMateria;
import model.Validaciones;
import model.condicion.CondicionInscripcion;

import java.util.ArrayList;
import java.util.List;

public class PlanDeEstudiosBuilder {
    private List<Materia> materias = new ArrayList<>();
    private int minimoOptativas;
    private CondicionInscripcion condicionInscripcion;

    public PlanDeEstudiosBuilder() {
    }

    public PlanDeEstudiosBuilder conMinimoOptativas(int minimoOptativas) {
        Validaciones.rangoNumerico(minimoOptativas, 0, Integer.MAX_VALUE, "El mínimo de optativas");
        this.minimoOptativas = minimoOptativas;
        return this;
    }

    public PlanDeEstudiosBuilder conCondicionInscripcion(CondicionInscripcion condicionInscripcion) {
        this.condicionInscripcion = condicionInscripcion;
        return this;
    }

    public Materia agregarMateriaObligatoria(String codigo, String nombre, int cuatrimestre, boolean tienePromocion) {
        Materia materia = new Materia(codigo, nombre, cuatrimestre, TipoMateria.OBLIGATORIA, tienePromocion);
        materias.add(materia);
        return materia;
    }

    public Materia agregarMateriaOptativa(String codigo, String nombre, int cuatrimestre, boolean tienePromocion) {
        Materia materia = new Materia(codigo, nombre, cuatrimestre, TipoMateria.OPTATIVA, tienePromocion);
        materias.add(materia);
        return materia;
    }

    public PlanDeEstudios build() {
        if (condicionInscripcion == null) {
            throw new IllegalStateException("Debe definir una condición de inscripción.");
        }
        if (materias.isEmpty()) {
            throw new IllegalStateException("El plan debe tener al menos una materia.");
        }

        // LÓGICA PARA OPTATIVAS INSUFICIENTES
        long totalOptativasCreadas = materias.stream().filter(Materia::esOptativa).count();
        if (totalOptativasCreadas < minimoOptativas) {
            throw new IllegalStateException("Plan Imposible: Exiges " + minimoOptativas +
                    " optativas para graduarse, pero solo agregaste " + totalOptativasCreadas + " al plan.");
        }

        return new PlanDeEstudios(materias, minimoOptativas, condicionInscripcion);
    }
}