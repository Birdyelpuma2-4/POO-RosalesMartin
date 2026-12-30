package ec.edu.epn.poo.proyecto;

public class Laboratorio {
    private final String codigo;
    private final String nombre;
    private final int numeroAula;
    private final String edificio;
    private final int capacidadMaxima;
    private int ocupacionActual;

    public Laboratorio(String codigo, String nombre, int numeroAula,
                       String edificio, int capacidadMaxima) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.numeroAula = numeroAula;
        this.edificio = edificio;
        if (capacidadMaxima > 0) {
            this.capacidadMaxima = capacidadMaxima;
        } else {
            this.capacidadMaxima = 1;
            System.out.println("Capacidad ingresada: " + capacidadMaxima
                    + " - Dato invalido. Se establece capacidad minima de 1.");
        }
        this.ocupacionActual = 0;
    }

    public String getNombre() { return nombre; }
    public int getCapacidadMaxima() { return capacidadMaxima; }
    public int getOcupacionActual() { return ocupacionActual; }
    public int getEspaciosDisponibles() { return capacidadMaxima - ocupacionActual; }

    public boolean registrarIngreso() {
        if (ocupacionActual < capacidadMaxima) {
            ocupacionActual++;
            System.out.println("Ingreso de " + ocupacionActual
                    + (ocupacionActual == 1 ? " estudiante" : " estudiantes"));
            return true;
        }
        System.out.println("Ingreso estudiante " + (ocupacionActual + 1)
                + " fallido: capacidad maxima alcanzada, sin cupos.");
        return false;
    }

    public boolean registrarSalida() {
        if (ocupacionActual > 0) {
            ocupacionActual--;
            System.out.println("Salida registrada. Estudiantes actuales: " + ocupacionActual);
            return true;
        }
        System.out.println("No hay estudiantes registrados.");
        return false;
    }

    @Override
    public String toString() {
        return "Laboratorio: " + nombre + "\nCodigo: " + codigo
                + "\nAula: " + numeroAula + "\nEdificio: " + edificio
                + "\nCapacidad maxima: " + capacidadMaxima
                + "\nOcupacion actual: " + ocupacionActual
                + "\nEspacios disponibles: " + getEspaciosDisponibles();
    }
}
