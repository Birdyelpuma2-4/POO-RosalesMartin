package ec.edu.epn.poo.proyecto;

public class EquipoMedicion extends Equipo {
    private boolean calibrado;

    public EquipoMedicion(String idEquipo, String nombre, boolean calibrado) {
        super(idEquipo, nombre);
        this.calibrado = calibrado;
    }

    public void setCalibrado(boolean calibrado) { this.calibrado = calibrado; }

    @Override
    public boolean estaDisponible() {
        return super.estaDisponible() && calibrado;
    }

    @Override
    public String getTipo() { return "Equipo de medicion"; }
}
