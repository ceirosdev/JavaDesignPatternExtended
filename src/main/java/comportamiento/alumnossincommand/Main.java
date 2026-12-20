package comportamiento.alumnossincommand;

public class Main {

    void main() {
        SistemaAlumnos sistema = new SistemaAlumnos();

        sistema.guardarAlumno();
        sistema.exportarPDF();
    }
}
