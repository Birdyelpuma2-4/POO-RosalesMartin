package ec.edu.epn.poo.proyecto;

public class Prestamo {
    private final String codigo;
    private final Estudiante estudiante;
    private final Laboratorio laboratorio;
    private final Equipo equipo;
    private final int horasSolicitadas;
    private String estado;

    public Prestamo(String codigo, Estudiante estudiante,
                    Laboratorio laboratorio, Equipo equipo, int horasSolicitadas) {
        this.codigo = codigo;
        this.estudiante = estudiante;
        this.laboratorio = laboratorio;
        this.equipo = equipo;
        this.horasSolicitadas = horasSolicitadas;
        this.estado = "PENDIENTE";
    }

    public String getEstado() { return estado; }
    public String getCodigo() { return codigo; }

    // Esta operacion representa la gestion administrativa desde Main.
    public boolean aprobar() {
        if (!estado.equals("PENDIENTE") || horasSolicitadas <= 0) {
            System.out.println("Solicitud " + codigo + " rechazada: datos invalidos.");
            return false;
        }
        if (!equipo.estaDisponible()) {
            System.out.println("Solicitud " + codigo + " rechazada: equipo no disponible.");
            return false;
        }
        if (!laboratorio.registrarIngreso()) {
            System.out.println("Solicitud " + codigo + " rechazada: sin cupos.");
            return false;
        }
        equipo.setEstado("PRESTADO");
        estado = "APROBADO";
        System.out.println("Solicitud " + codigo + " aprobada para "
                + estudiante.getMatricula() + ".");
        return true;
    }

    public boolean finalizar() {
        if (!estado.equals("APROBADO")) {
            System.out.println("Solicitud " + codigo + " no puede finalizarse.");
            return false;
        }
        laboratorio.registrarSalida();
        equipo.setEstado("DISPONIBLE");
        equipo.registrarUso(horasSolicitadas);
        estado = "FINALIZADO";
        System.out.println("Solicitud " + codigo + " finalizada.");
        return true;
    }
}
