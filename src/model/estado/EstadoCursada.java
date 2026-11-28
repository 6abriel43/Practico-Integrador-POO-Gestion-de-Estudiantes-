package model.estado;

import model.Cursada;

public interface EstadoCursada {
    void aprobarParcial(Cursada cursada);
    void desaprobarParcial(Cursada cursada);
    void aprobarCursada(Cursada cursada); //NUEVO AÑADIDO subir al UML
    void aprobarFinal(Cursada cursada);
    void desaprobarFinal(Cursada cursada);
    void promocionar(Cursada cursada);
    void desaprobarCursada(Cursada cursada);
    default boolean esCursadaAprobada(){
        return false;
    }
}
