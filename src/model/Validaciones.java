package model;

public final class Validaciones {

    private Validaciones() {
    }

    public static String textoObligatorio(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " no puede estar vacío.");
        }
        return valor.trim();
    }

    public static void soloDigitos(String valor, int min, int max, String campo) {
        String limpio = textoObligatorio(valor, campo);
        if (!limpio.matches("\\d{" + min + "," + max + "}")) {
            throw new IllegalArgumentException(
                    campo + " debe ser numérico, de entre " + min + " y " + max + " dígitos.");
        }
    }

    public static void soloLetrasEspacios(String valor, String campo) {
        String limpio = textoObligatorio(valor, campo);
        if (!limpio.matches("[A-Za-zÁÉÍÓÚÜÑáéíóúüñ' ]+")) {
            throw new IllegalArgumentException(
                    campo + " solo puede contener letras y espacios.");
        }
    }

    public static void rangoNumerico(int valor, int min, int max, String campo) {
        if (valor < min || valor > max) {
            throw new IllegalArgumentException(
                    campo + " debe estar entre " + min + " y " + max + ".");
        }
    }
}