package ec.edu.epn.poo.proyecto;

public class Main {
    public static void main(String[] args) {
        // Ejemplo: uno de los cuatro laboratorios incluidos en el alcance.
        Laboratorio laboratorio = new Laboratorio("ITID524L",
                "Laboratorio de Comunicacion Digital", 1, "E16", 2);
        Estudiante e1 = new Estudiante("Ana", "ID01", "2026001", "TIC");
        Estudiante e2 = new Estudiante("Luis", "ID02", "2026002", "TIC");
        Estudiante e3 = new Estudiante("Maria", "ID03", "2026003", "TIC");

        EquipoComputo pc1 = new EquipoComputo("PC01", "Computadora 1",
                "Linux", new String[]{"MATLAB", "Proteus", "Arduino IDE", "Terminal"});
        EquipoMedicion osciloscopio = new EquipoMedicion("OSC01", "Osciloscopio", true);
        EquipoDesarrollo arduino = new EquipoDesarrollo("ARD01", "Arduino UNO", true);

        // Polimorfismo: distintas clases hijas tratadas como Equipo.
        Equipo[] inventario = {pc1, osciloscopio, arduino};
        System.out.println("=== TIPOS DE EQUIPO ===");
        for (Equipo equipo : inventario) {
            System.out.println(equipo.getNombre() + " | " + equipo.getTipo()
                    + " | Disponible: " + (equipo.estaDisponible() ? "SI" : "NO"));
        }
        System.out.println("MATLAB instalado: " + (pc1.tienePrograma("MATLAB") ? "SI" : "NO"));

        // El estudiante solicita; la aprobacion se simula desde Main.
        Prestamo p1 = new Prestamo("P01", e1, laboratorio, pc1, 2);
        Prestamo p2 = new Prestamo("P02", e2, laboratorio, osciloscopio, 1);
        Prestamo p3 = new Prestamo("P03", e3, laboratorio, arduino, 2);

        System.out.println("\n=== APROBACION DE SOLICITUDES ===");
        p1.aprobar();
        p2.aprobar();
        p3.aprobar(); // Rechazada por cupo maximo.

        System.out.println("\n=== FINALIZACION ===");
        p1.finalizar();
        System.out.println("Ocupacion final: " + laboratorio.getOcupacionActual());
        System.out.println("Horas acumuladas PC01: " + pc1.getHorasUso());
    }
}
