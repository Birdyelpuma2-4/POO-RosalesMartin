package ec.edu.epn.poo.proyecto;

public class EquipoDesarrollo extends Equipo {
    private boolean funcional;

    public EquipoDesarrollo(String idEquipo, String nombre, boolean funcional) {
        super(idEquipo, nombre);
        this.funcional = funcional;
    }

    public void setFuncional(boolean funcional) { this.funcional = funcional; }

    @Override
    public boolean estaDisponible() {
        return super.estaDisponible() && funcional;
    }

    @Override
    public String getTipo() { return "Equipo de desarrollo"; }
}
