/**
 * Clase Base o Superclase: Estudiante
 * Contiene la estructura y atributos comunes para todos los alumnos.
 */
public class Estudiante {
    // Atributos con visibilidad protected para permitir el acceso directo en las subclases
    protected String matricula;
    protected String nombre;

    /**
     * Constructor de la clase base.
     */
    public Estudiante(String matricula, String nombre) {
        this.matricula = matricula;
        this.nombre = nombre;
    }

    /**
     * Método base para mostrar la información general del estudiante.
     */
    public void mostrarInformacion() {
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nombre: " + nombre);
    }
}