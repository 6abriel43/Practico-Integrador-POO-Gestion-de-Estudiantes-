package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Materia {
    private String codigo;
    private String nombre;
    private int cuatrimestre;
    private TipoMateria tipo;
    private boolean tienePromocion;
    private List<Materia> correlativas;

    public Materia(String codigo, String nombre, int cuatrimestre, TipoMateria tipo, boolean tienePromocion) {
        this.codigo=Validaciones.textoObligatorio(codigo, "El código de la materia");
        this.nombre=Validaciones.textoObligatorio(nombre, "El nombre de la materia");
        Validaciones.rangoNumerico(cuatrimestre, 1, Integer.MAX_VALUE, "El cuatrimestre");
        this.cuatrimestre=cuatrimestre;
        this.tipo=tipo;
        this.tienePromocion=tienePromocion;
        this.correlativas=new ArrayList<>();
    }

    //GETTERS
    public String getCodigo() {
        return codigo;
    }
    public String getNombre() {
        return nombre;
    }
    public int getCuatrimestre() {
        return cuatrimestre;
    }

    public TipoMateria getTipo() {
        return tipo;
    }
    public boolean tienePromocion() {
        return tienePromocion;
    }
    public List<Materia> getCorrelativas() {
        return Collections.unmodifiableList(correlativas);
    }

    public void agregarCorrelativa(Materia materia) {
        if (!correlativas.contains(materia)) {
            correlativas.add(materia);
        }
    }

    //OBLIGATOREIDAD Y OPTATIVA
    public boolean esObligatoria() {
        return tipo == TipoMateria.OBLIGATORIA;
    }
    public boolean esOptativa() {
        return tipo == TipoMateria.OPTATIVA;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Materia)) return false;
        Materia materia = (Materia) o;
        return codigo.equals(materia.codigo);
    }

    @Override
    public int hashCode() {
        return codigo.hashCode();
    }
}
