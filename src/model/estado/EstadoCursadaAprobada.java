package model.estado;

import model.Cursada;

public class EstadoCursadaAprobada implements EstadoCursada {

    @Override
    public void aprobarParcial(Cursada cursada){
    }

    @Override
    public void desaprobarParcial(Cursada cursada){
    }

    @Override
    public void aprobarCursada(Cursada cursada) {

    }

    @Override
    public void desaprobarCursada(Cursada cursada) {
    }

    @Override
    public void aprobarFinal(Cursada cursada){
      cursada.setFinalAprobado(true);
    }

    @Override
    public void desaprobarFinal(Cursada cursada) {
        cursada.setFinalAprobado(false);
    }

    @Override
    public void promocionar(Cursada cursada) {
        throw new IllegalStateException("No es apto para promocion");
    }

    @Override
    public boolean esCursadaAprobada() {
        return true;
    }
}
