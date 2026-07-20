/**
 * Clase Principal: Instancia los objetos de las subclases y prueba la herencia.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN ESTUDIANTIL (HERENCIA) ===\n");

        // Instancia y prueba de la subclase EstudianteLicenciatura
        EstudianteLicenciatura e1 = new EstudianteLicenciatura("A123456", "Azael Tamez", "Ing. en Sistemas Computacionales");
        e1.mostrarInformacion();        // Prueba del método heredado y sobrescrito
        e1.realizarServicioSocial();    // Prueba del método exclusivo

        System.out.println("\n------------------------------------------------\n");

        // Instancia y prueba de la subclase EstudiantePosgrado
        EstudiantePosgrado e2 = new EstudiantePosgrado("P987654", "Carlos López", "Optimización de Sistemas Operativos");
        e2.mostrarInformacion();        // Prueba del método heredado y sobrescrito
        e2.defenderTesis();             // Prueba del método exclusivo
    }
}