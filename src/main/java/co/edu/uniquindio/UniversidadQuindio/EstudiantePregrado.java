package co.edu.uniquindio.UniversidadQuindio;

public class EstudiantePregrado extends Estudiante {

    private int puntajeIngreso;

    public EstudiantePregrado() {

    }

    public EstudiantePregrado (String cedula, String nombre, int puntajeIngreso) {
        super(cedula, nombre);
        this.puntajeIngreso = puntajeIngreso;
    }

    public double getPuntajeIngreso() {
        return puntajeIngreso;
    }
    public void setPuntajeIngreso(int puntajeIngreso) {
        this.puntajeIngreso = puntajeIngreso;
    }
    @Override
    public String toString() {
        return super.toString() + ", puntajeIngreso=" + puntajeIngreso;
    }
}
