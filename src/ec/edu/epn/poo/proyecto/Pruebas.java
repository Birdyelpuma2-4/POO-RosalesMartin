package ec.edu.epn.poo.proyecto;

public class Pruebas {
    public static void main(String[] args) {
        System.out.println("=== PRUEBAS DE VALIDACION ===");
        Laboratorio lab = new Laboratorio("LAB01", "Laboratorio de Informatica", 1, "E16", -3);
        System.out.println("Capacidad segura: " + lab.getCapacidadMaxima());

        EquipoMedicion medidor = new EquipoMedicion("OSC02", "Osciloscopio", false);
        System.out.println("Medidor sin calibrar disponible: "
                + (medidor.estaDisponible() ? "SI" : "NO"));
        medidor.setCalibrado(true);
        System.out.println("Medidor calibrado disponible: "
                + (medidor.estaDisponible() ? "SI" : "NO"));

        EquipoComputo pc = new EquipoComputo("PC02", "Computadora 2", "Windows 11",
                new String[]{"MATLAB", "Arduino IDE"});
        System.out.println("Proteus instalado: " + (pc.tienePrograma("Proteus") ? "SI" : "NO"));
        System.out.println("Estado desconocido aceptado: "
                + (pc.setEstado("DANADO") ? "SI" : "NO"));
    }
}
