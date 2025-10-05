package co.edu.uniquindio.UniversidadQuindio;

public class EstudiantePosgrado extends Estudiante {

    private String fechaGraduacion;

    public EstudiantePosgrado() {

    }

    public EstudiantePosgrado(String cedula, String nombre, String fechaGraduacion) {
        super(cedula, nombre);
        this.fechaGraduacion = fechaGraduacion;
    }
    public String getFechaGraduacion() {
        return fechaGraduacion;
    }
    public void setFechaGraduacion(String fechaGraduacion) {
        this.fechaGraduacion = fechaGraduacion;
    }
    @Override
    public String toString() {
        return super.toString() + ", fechaGraduacion=" + fechaGraduacion +
                '\'';
    }
}
