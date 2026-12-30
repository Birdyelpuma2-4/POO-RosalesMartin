package ec.edu.epn.poo.proyecto;

public abstract class Equipo {
    private final String idEquipo;
    private final String nombre;
    private String estado;
    private int horasUso;

    public Equipo(String idEquipo, String nombre) {
        this.idEquipo = idEquipo;
        this.nombre = nombre;
        this.estado = "DISPONIBLE";
        this.horasUso = 0;
    }

    public String getIdEquipo() { return idEquipo; }
    public String getNombre() { return nombre; }
    public String getEstado() { return estado; }
    public int getHorasUso() { return horasUso; }

    public boolean setEstado(String nuevoEstado) {
        if (nuevoEstado == null) return false;
        if (nuevoEstado.equals("DISPONIBLE") || nuevoEstado.equals("PRESTADO")
                || nuevoEstado.equals("MANTENIMIENTO")) {
            estado = nuevoEstado;
            return true;
        }
        return false;
    }

    public boolean registrarUso(int horas) {
        if (horas <= 0) return false;
        horasUso += horas;
        return true;
    }

    public boolean estaDisponible() { return estado.equals("DISPONIBLE"); }
    public abstract String getTipo();
}
