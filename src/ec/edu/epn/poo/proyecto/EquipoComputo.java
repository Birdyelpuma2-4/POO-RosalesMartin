package ec.edu.epn.poo.proyecto;

public class EquipoComputo extends Equipo {
    private final String sistemaOperativo;
    private final String[] programasInstalados;

    public EquipoComputo(String idEquipo, String nombre,
                         String sistemaOperativo, String[] programasInstalados) {
        super(idEquipo, nombre);
        this.sistemaOperativo = sistemaOperativo;
        this.programasInstalados = programasInstalados;
    }

    public String getSistemaOperativo() { return sistemaOperativo; }

    public void mostrarProgramas() {
        System.out.println("Programas disponibles en " + getNombre() + ":");
        for (String programa : programasInstalados) {
            System.out.println("- " + programa);
        }
    }

    public boolean tienePrograma(String programa) {
        if (programa == null) return false;
        for (String instalado : programasInstalados) {
            if (instalado != null && instalado.equalsIgnoreCase(programa)) return true;
        }
        return false;
    }

    @Override
    public String getTipo() { return "Equipo de computo"; }
}
