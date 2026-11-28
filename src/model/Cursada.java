package model;

import model.estado.EstadoCursada;
import model.estado.EstadoInscripto;

public class Cursada {
    private Alumno alumno;
    private Materia materia;
    private int anio;
    private int cuatrimestre;
    private Integer notaParcial;
    private Integer notaFinal;
    private EstadoCursada estado;
    private boolean finalAprobado;

    public Cursada(Alumno alumno, Materia materia, int anio, int cuatrimestre){
        if (alumno == null) {
            throw new IllegalArgumentException("La cursada debe tener un alumno.");
        }
        if (materia == null) {
            throw new IllegalArgumentException("La cursada debe tener una materia.");
        }
        Validaciones.rangoNumerico(anio, 1, Integer.MAX_VALUE, "El año");
        Validaciones.rangoNumerico(cuatrimestre, 1, 2, "El cuatrimestre");
        this.alumno = alumno;
        this.materia = materia;
        this.anio = anio;
        this.cuatrimestre = cuatrimestre;
        this.estado = new EstadoInscripto();
        this.finalAprobado = false;
        alumno.agregarCursada(this);
    }

    public Alumno getAlumno() {
        return alumno;
    }
    public Materia getMateria() {
        return materia;
    }
    public int getAnio() {
        return anio;
    }
    public int getCuatrimestre() {
        return cuatrimestre;
    }
    public Integer getNotaParcial() {
        return notaParcial;
    }
    public Integer getNotaFinal() {
        return notaFinal;
    }

    public EstadoCursada getEstado() {
        return estado;
    }

    public void registrarParcialAprobado(int nota) {
        this.notaParcial = nota;
        estado.aprobarParcial(this);
    }

    public void registrarCursadaAprobada(int nota) {
        this.notaParcial = nota;
        estado.aprobarCursada(this);
    }

    public void registrarCursadaDesaprobada(int nota) {
        this.notaParcial = nota;
        estado.desaprobarCursada(this);
    }

    public void registrarParcialDesaprobado(int nota) {
        this.notaParcial = nota;
        estado.desaprobarParcial(this);
    }
    //CURSADA APROBADA
    public void registrarFinalAprobado(int nota) {
        this.notaFinal = nota;
        estado.aprobarFinal(this);
    }
   //CURSADA DESAPROBADA
    public void registrarFinalDesaprobado(int nota) {
        this.notaFinal = nota;
        estado.desaprobarFinal(this);
    }

    public void promocionar(int notaPromocion) {
        this.notaParcial = notaPromocion;
        estado.promocionar(this);
    }

    public boolean tieneCursadaAprobada() {
        return estado.esCursadaAprobada();
    }

    public boolean tieneFinalAprobado() {
        return finalAprobado;
    }

    public void setEstado(EstadoCursada estado) {
        this.estado = estado;
    }

    public void setFinalAprobado(boolean finalAprobado) {
        this.finalAprobado = finalAprobado;
    }

}
