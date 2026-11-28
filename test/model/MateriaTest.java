package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MateriaTest {

    @Test
    void rechazaCodigoNombreVaciosYCuatrimestreInvalido() {
        assertThrows(IllegalArgumentException.class,
                () -> new Materia("", "Algebra", 1, TipoMateria.OBLIGATORIA, false));
        assertThrows(IllegalArgumentException.class,
                () -> new Materia("MAT1", "   ", 1, TipoMateria.OBLIGATORIA, false));
        assertThrows(IllegalArgumentException.class,
                () -> new Materia("MAT1", "Algebra", 0, TipoMateria.OBLIGATORIA, false));
        assertThrows(IllegalArgumentException.class,
                () -> new Materia("MAT1", "Algebra", -1, TipoMateria.OBLIGATORIA, false));
    }
}