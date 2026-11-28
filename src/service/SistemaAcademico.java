package service;

import model.Alumno;
import model.Carrera;
import model.Materia;
import model.plan.PlanDeEstudios;
import service.excepcions.AlumnoNoEncontradoException;
import service.excepcions.CarreraNoEncontradaException;
import service.excepcions.InscripcionNoPermitidaException;
import service.excepcions.MateriaNoEncontradaException;

import java.util.List;

public interface SistemaAcademico {

    List<Carrera> listarCarreras();

    List<Alumno> listarAlumnos();

    Alumno crearAlumno(int legajo, String dni, String nombre, String apellido);

    Carrera crearCarreraConPlan(String codigo, String nombre, PlanDeEstudios plan);

    void inscribirAlumnoEnCarrera(int legajo, String codCarrera)
       throws AlumnoNoEncontradoException, CarreraNoEncontradaException, InscripcionNoPermitidaException;

    void inscribirAlumnoEnMateria(int legajo, String codCarrera,String codMateria, int anio, int cuatrimestre)
       throws AlumnoNoEncontradoException, CarreraNoEncontradaException, MateriaNoEncontradaException, InscripcionNoPermitidaException;

    List<Materia> materiasQuePuedeCursar(int legajo, String codCarrera)
            throws AlumnoNoEncontradoException, CarreraNoEncontradaException;

    boolean alumnoTerminoCarrera(int legajo, String codCarrera)
         throws AlumnoNoEncontradoException, CarreraNoEncontradaException;

    Alumno buscarAlumnoPorLegajo(int legajo) throws AlumnoNoEncontradoException;
}

