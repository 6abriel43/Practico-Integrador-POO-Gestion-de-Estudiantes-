package model.estado;

import model.Cursada;

public class EstadoParcialDesaprobado implements EstadoCursada{

    @Override
    public void aprobarParcial(Cursada cursada) {
        cursada.setEstado(new EstadoParcialAprobado());
    }

    @Override
    public void desaprobarParcial(Cursada cursada) {
        cursada.setEstado(new EstadoCursadaDesaprobada());
    }

    @Override
    public void aprobarCursada(Cursada cursada) {

    }

    @Override
    public void desaprobarCursada(Cursada cursada) {
        throw new IllegalStateException("No puede cerrar una cursada si tiene el parcial desaprobado");
    }

    @Override
    public void aprobarFinal(Cursada cursada) {
       throw new IllegalStateException("No puede rendir un examen final con parcial desaprobado!");
    }

    @Override
    public void desaprobarFinal(Cursada cursada) {

    }

    @Override
    public void promocionar(Cursada cursada) {
        throw new IllegalStateException("No puede promocionar con parcial desaprobado!");
    }
}
