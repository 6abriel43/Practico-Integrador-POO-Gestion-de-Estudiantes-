package model.estado;

import model.Cursada;

public class EstadoPromocionada implements EstadoCursada {

    @Override
    public void aprobarParcial(Cursada cursada){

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
        //se considera final aprobado porque promocióno
        cursada.setFinalAprobado(true);
    }

    @Override
    public void desaprobarFinal(Cursada cursada){
        // no tiene sentido desaprobar final en promoción
        throw new IllegalStateException("La materia ya fue promocionada ):D");
    }

    @Override
    public void promocionar(Cursada cursada){

    }

    @Override
    public boolean esCursadaAprobada(){
        return true;
    }
}
