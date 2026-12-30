package ec.edu.epn.poo.proyecto;

public class Estudiante {
    private final String nombre;
    private final String id;
    private final String matricula;
    private String carrera;

    public Estudiante(String nombre, String id, String matricula, String carrera) {
        this.nombre = nombre;
        this.id = id;
        this.matricula = matricula;
        this.carrera = carrera;
    }

    public String getMatricula() { return matricula; }
    public String getNombre() { return nombre; }
    public String getCarrera() { return carrera; }

    public boolean setCarrera(String nuevaCarrera) {
        if (nuevaCarrera == null || nuevaCarrera.trim().equals("")) return false;
        carrera = nuevaCarrera;
        return true;
    }

    @Override
    public String toString() { return nombre + " (matricula " + matricula + ")"; }
}
