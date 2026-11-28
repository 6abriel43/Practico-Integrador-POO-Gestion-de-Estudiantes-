package service;

import model.Alumno;
import model.Carrera;
import model.Cursada;
import model.Materia;
import model.plan.PlanDeEstudios;
import service.excepcions.AlumnoNoEncontradoException;
import service.excepcions.CarreraNoEncontradaException;
import service.excepcions.InscripcionNoPermitidaException;
import service.excepcions.MateriaNoEncontradaException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SistemaAcademicoImplementacion implements SistemaAcademico {
    private Map<Integer, Alumno> alumnos = new HashMap<>();
    private Map<String, Carrera> carreras = new HashMap<>();

    @Override
    public List<Carrera> listarCarreras() {
        return new ArrayList<>(carreras.values());
    }

    @Override
    public List<Alumno> listarAlumnos() {
        return new ArrayList<>(alumnos.values());
    }


    @Override
    public Alumno crearAlumno(int legajo, String dni, String nombre, String apellido) {
        Alumno alumno = new Alumno(legajo, dni, nombre, apellido);
        alumnos.put(legajo, alumno);
        return alumno;
    }

    @Override
    public Carrera crearCarreraConPlan(String codigo, String nombre, PlanDeEstudios plan) {
        Carrera carrera = new Carrera(codigo, nombre, plan);
        carreras.put(codigo, carrera);
        return carrera;
    }

    @Override
    public void inscribirAlumnoEnCarrera(int legajo, String codCarrera) throws AlumnoNoEncontradoException, CarreraNoEncontradaException, InscripcionNoPermitidaException {
        Alumno alumno = obtenerAlumno(legajo);
        if (alumno.getCarrera() != null) {
            throw new InscripcionNoPermitidaException("El alumno ya está inscripto en la carrera: " + alumno.getCarrera().getNombre());
        }
        Carrera carrera = obtenerCarrera(codCarrera);
        alumno.setCarrera(carrera);
    }

    @Override
    public void inscribirAlumnoEnMateria(int legajo, String codCarrera, String codMateria, int anio, int cuatrimestre)
            throws AlumnoNoEncontradoException, CarreraNoEncontradaException, MateriaNoEncontradaException, InscripcionNoPermitidaException {
        Alumno alumno = obtenerAlumno(legajo);
        Carrera carrera = obtenerCarrera(codCarrera);
        if (alumno.getCarrera() == null || !alumno.getCarrera().equals(carrera)) {
            throw new InscripcionNoPermitidaException("El alumno no pertenece a la carrera");
        }
        Materia materia = obtenerMateria(carrera, codMateria);
        PlanDeEstudios plan = carrera.getPlanDeEstudios();

        if (!plan.getCondicionInscripcion().puedeInscribirse(alumno, materia, plan, materia.getCuatrimestre())) {
            throw new InscripcionNoPermitidaException("El alumno no cumple las condiciones para inscribirse");
        }
        new Cursada(alumno, materia, anio, cuatrimestre);
    }

    @Override
    public List<Materia> materiasQuePuedeCursar(int legajo, String codCarrera)
            throws AlumnoNoEncontradoException, CarreraNoEncontradaException {
        Alumno alumno = obtenerAlumno(legajo);
        Carrera carrera = obtenerCarrera(codCarrera);
        if (alumno.getCarrera() == null || !alumno.getCarrera().equals(carrera)) {
            return new ArrayList<>();
        }
        return carrera.getPlanDeEstudios().materiasQuePuedeCursar(alumno);
    }

    @Override
    public boolean alumnoTerminoCarrera(int legajo, String codCarrera) throws AlumnoNoEncontradoException, CarreraNoEncontradaException {
        Alumno alumno = obtenerAlumno(legajo);
        Carrera carrera = obtenerCarrera(codCarrera);
        if (alumno.getCarrera() == null || !alumno.getCarrera().equals(carrera)) {
            return false;
        }
        return carrera.getPlanDeEstudios().puedeGraduarse(alumno);
    }

    private Alumno obtenerAlumno(int legajo) throws AlumnoNoEncontradoException {
        Alumno alumno = alumnos.get(legajo);
        if (alumno == null) {
            throw new AlumnoNoEncontradoException("No existe alumno con legajo: " + legajo);
        }
        return alumno;
    }

    private Carrera obtenerCarrera(String codCarrera) throws CarreraNoEncontradaException {
        Carrera carrera = carreras.get(codCarrera);
        if (carrera == null) {
            throw new CarreraNoEncontradaException("No existe carrera con código: " + codCarrera);
        }
        return carrera;
    }

    private Materia obtenerMateria(Carrera carrera, String codMateria) throws MateriaNoEncontradaException {
        return carrera.getPlanDeEstudios().getMaterias().stream()
                .filter(m -> m.getCodigo().equals(codMateria))
                .findFirst()
                .orElseThrow(() -> new MateriaNoEncontradaException("No existe materia con código: " + codMateria));
    }

    @Override
    public Alumno buscarAlumnoPorLegajo(int legajo)
            throws AlumnoNoEncontradoException {
        return obtenerAlumno(legajo);
    }
}