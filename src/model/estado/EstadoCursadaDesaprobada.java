package model.estado;

import model.Cursada;

public class EstadoCursadaDesaprobada implements EstadoCursada {

    @Override
    public void aprobarParcial(Cursada cursada){
        throw new IllegalStateException("Debe recursar la materia");
    }

    @Override
    public void desaprobarParcial(Cursada cursada){

    }

    @Override
    public void desaprobarCursada(Cursada cursada) {
    }

    @Override
    public void aprobarCursada(Cursada cursada) {
    }

    @Override
    public void aprobarFinal(Cursada cursada){
        throw new IllegalStateException("Debe recursar la materia");
    }

    @Override
    public void desaprobarFinal(Cursada cursada){

    }

    @Override
    public void promocionar(Cursada cursada) {
        throw new IllegalStateException("Debe recursar la materia");
    }
}
