package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class Alumno {
    private int legajo;
    private String dni;
    private String nombre;
    private String apellido;

    private Carrera carrera;
    private List<Cursada> cursadas;

    public Alumno(int legajo, String dni, String nombre, String apellido){
        Validaciones.rangoNumerico(legajo, 1, Integer.MAX_VALUE, "El legajo");
        Validaciones.soloDigitos(dni, 7, 8, "El DNI");
        this.legajo=legajo;
        this.dni=dni.trim();
        this.nombre=Validaciones.textoObligatorio(nombre, "El nombre");
        this.apellido=Validaciones.textoObligatorio(apellido, "El apellido");
        this.cursadas = new ArrayList<>();
    }

    //GETTERS
    public int getLegajo() {
        return legajo;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    public Carrera getCarrera() {
        return carrera;
    }

    public List<Cursada> getCursadas() {
        return Collections.unmodifiableList(cursadas);
    }

    //SETTERS
    public void setNombre(String nombre) {
        this.nombre = Validaciones.textoObligatorio(nombre, "El nombre");
    }

    public void setApellido(String apellido) {
        this.apellido = Validaciones.textoObligatorio(apellido, "El apellido");
    }

    public void setCarrera(Carrera carrera) {
        this.carrera = carrera;
    }

    void agregarCursada(Cursada cursada) {
        this.cursadas.add(cursada);
    }

    public Optional<Cursada> ultimaCursadaDe(Materia materia) {
        // La lista mantiene el orden temporal. Recorremos de atrás hacia adelante
        // para obtener siempre la inscripción más reciente
        for (int i = cursadas.size() - 1; i >= 0; i--) {
            if (cursadas.get(i).getMateria().equals(materia)) {
                return Optional.of(cursadas.get(i));
            }
        }
        return Optional.empty();
    }

    public boolean aproboCursada(Materia materia) {
        return ultimaCursadaDe(materia)
                .map(Cursada::tieneCursadaAprobada)
                .orElse(false);
    }

    public boolean aproboFinal(Materia materia) {
        return ultimaCursadaDe(materia)
                .map(Cursada::tieneFinalAprobado)
                .orElse(false);
    }
    @Override
    public String toString() {
        return legajo + " - " + getNombreCompleto();
    }
}
