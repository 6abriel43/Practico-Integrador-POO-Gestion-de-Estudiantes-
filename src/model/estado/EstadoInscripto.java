package model.estado;

import model.Cursada;

public class EstadoInscripto implements EstadoCursada{

    @Override
    public void aprobarParcial(Cursada cursada) {
    cursada.setEstado(new EstadoParcialAprobado());
    }

    @Override
    public void desaprobarParcial(Cursada cursada) {
     cursada.setEstado(new EstadoParcialDesaprobado());
    }

    @Override
    public void aprobarCursada(Cursada cursada) {

    }

    @Override
    public void desaprobarCursada(Cursada cursada) {
        throw new IllegalStateException("No puede cerrar una cursada sin antes tener el parcial aprobado.");
    }

    @Override
    public void aprobarFinal(Cursada cursada) {
      throw new IllegalStateException("No puede rendir final sin tener la cursada aprobada");
    }

    @Override
    public void desaprobarFinal(Cursada cursada) {
        throw new IllegalStateException("No puede rendir final sin tener la cursada aprobada");
    }

    @Override
    public void promocionar(Cursada cursada) {
        throw new IllegalStateException("No puede promocionar desde el model.estado Inscripto");
    }
}
