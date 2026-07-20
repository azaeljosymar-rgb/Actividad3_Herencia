/**
 * Clase Derivada: EstudianteLicenciatura
 * Hereda miembros de la clase base 'Estudiante' utilizando 'extends'.
 */
public class EstudianteLicenciatura extends Estudiante {
    // Atributo exclusivo de la subclase
    private String carrera;

    /**
     * Constructor que reutiliza los atributos de la clase base.
     */
    public EstudianteLicenciatura(String matricula, String nombre, String carrera) {
        super(matricula, nombre); // Llamada al constructor de la clase base
        this.carrera = carrera;
    }

    /**
     * Sobrescritura de método (@Override).
     */
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Nivel: Licenciatura | Carrera: " + carrera);
    }

    /**
     * Método exclusivo de la subclase EstudianteLicenciatura.
     */
    public void realizarServicioSocial() {
        System.out.println("El alumno " + nombre + " ha iniciado el registro de su Servicio Social.");
    }
}