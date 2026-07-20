/**
 * Clase Derivada: EstudiantePosgrado
 * Hereda miembros de la clase base 'Estudiante' utilizando 'extends'.
 */
public class EstudiantePosgrado extends Estudiante {
    // Atributo exclusivo de la subclase
    private String temaTesis;

    /**
     * Constructor que utiliza 'super'.
     */
    public EstudiantePosgrado(String matricula, String nombre, String temaTesis) {
        super(matricula, nombre); // Invocación a la superclase
        this.temaTesis = temaTesis;
    }

    /**
     * Sobrescritura de método (@Override).
     */
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Nivel: Posgrado | Tema de Tesis: " + temaTesis);
    }

    /**
     * Método exclusivo de la subclase EstudiantePosgrado.
     */
    public void defenderTesis() {
        System.out.println("El estudiante " + nombre + " está en la sesión de defensa de tesis: " + temaTesis);
    }
}