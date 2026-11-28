package model;

import model.estado.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CursadaEstadoTest {

    private Cursada nuevaCursada() {
        Alumno alumno = new Alumno(10, "40555666", "Carlos", "Ruiz");
        Materia materia = new Materia("POO", "Programacion II", 2, TipoMateria.OBLIGATORIA, true);
        return new Cursada(alumno, materia, 2026, 1);
    }

    @Test
    void flujoNormalHastaAprobarFinal() {
        Cursada cursada = nuevaCursada();
        assertInstanceOf(EstadoInscripto.class, cursada.getEstado());

        cursada.registrarParcialAprobado(7);
        assertInstanceOf(EstadoParcialAprobado.class, cursada.getEstado());
        assertFalse(cursada.tieneCursadaAprobada());

        cursada.registrarCursadaAprobada(7);
        assertInstanceOf(EstadoCursadaAprobada.class, cursada.getEstado());
        assertTrue(cursada.tieneCursadaAprobada());
        assertFalse(cursada.tieneFinalAprobado());

        cursada.registrarFinalAprobado(8);
        assertTrue(cursada.tieneFinalAprobado());
    }

    @Test
    void flujoPromocionApruebaCursadaYFinal() {
        Cursada cursada = nuevaCursada();
        cursada.registrarParcialAprobado(9);
        cursada.promocionar(9);

        assertInstanceOf(EstadoPromocionada.class, cursada.getEstado());
        assertTrue(cursada.tieneCursadaAprobada());
        assertTrue(cursada.tieneFinalAprobado());
    }

    @Test
    void transicionesInvalidasLanzanIllegalStateException() {
        Cursada cursada = nuevaCursada();

        assertThrows(IllegalStateException.class, () -> cursada.registrarFinalAprobado(7));
        assertThrows(IllegalStateException.class, () -> cursada.promocionar(9));
        assertThrows(IllegalStateException.class, () -> cursada.registrarCursadaDesaprobada(2));

        cursada.registrarParcialAprobado(7);
        assertThrows(IllegalStateException.class, () -> cursada.registrarFinalAprobado(8));
    }

    @Test
    void rechazaAnioOCuatrimestreInvalidos() {
        Alumno alumno = new Alumno(10, "40555666", "Carlos", "Ruiz");
        Materia materia = new Materia("POO", "Programacion II", 2, TipoMateria.OBLIGATORIA, true);

        assertThrows(IllegalArgumentException.class, () -> new Cursada(alumno, materia, 0, 1));
        assertThrows(IllegalArgumentException.class, () -> new Cursada(alumno, materia, 2026, 0));
        assertThrows(IllegalArgumentException.class, () -> new Cursada(alumno, materia, 2026, 3));
    }
}
