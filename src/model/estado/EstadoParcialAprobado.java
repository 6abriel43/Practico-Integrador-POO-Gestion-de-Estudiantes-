package model.estado;

import model.Cursada;

public class EstadoParcialAprobado implements EstadoCursada{
    @Override
    public void aprobarParcial(Cursada cursada) {
        //no cambia, ya esta aprobada
    }

    @Override
    public void desaprobarParcial(Cursada cursada) {
     cursada.setEstado(new EstadoParcialDesaprobado());
    }

    @Override
    public void desaprobarCursada(Cursada cursada) {
        cursada.setEstado(new EstadoCursadaDesaprobada());
    }

    @Override
    public void aprobarFinal(Cursada cursada) {
        throw new IllegalStateException("Debe tener la cursada aprobada (cerrada) antes de rendir un final.");
    }

    @Override
    public void aprobarCursada(Cursada cursada){
        cursada.setEstado(new EstadoCursadaAprobada());
    }

    @Override
    public void desaprobarFinal(Cursada cursada) {
        throw new IllegalStateException("Debe tener la cursada aprobada (cerrada) antes de rendir un final.");
    }
    
    @Override
    public void promocionar(Cursada cursada) {
      cursada.setEstado(new EstadoPromocionada());
      cursada.setFinalAprobado(true);
    }
}
