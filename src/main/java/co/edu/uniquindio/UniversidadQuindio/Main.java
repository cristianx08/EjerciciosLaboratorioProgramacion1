package co.edu.uniquindio.UniversidadQuindio;


public class Main {
    public static void main(String[] args) {
        inicialiadordatos();
    }

    public static void inicialiadordatos() {
        EstudiantePregrado estudiantePre = new EstudiantePregrado();
        estudiantePre.setCedula("1234567890");
        estudiantePre.setNombre("Fernando Burbano");
        estudiantePre.setPuntajeIngreso(345);

        EstudiantePosgrado estudiantePos = new EstudiantePosgrado();
        estudiantePos.setCedula("1432654098");
        estudiantePos.setNombre("Luis Alberto Posada");
        estudiantePos.setFechaGraduacion("20/12/2024");

        System.out.println("Informacion del estudiante de pregrado: ");
        System.out.println(estudiantePre);
        System.out.println("\nInformacion del estudiante de posgrado: ");
        System.out.println(estudiantePos);

    }
}
