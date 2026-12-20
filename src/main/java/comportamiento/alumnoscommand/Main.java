package comportamiento.alumnoscommand;

public class Main {

    void main() {
        Command guardar = new GuardarAlumnoCommand();
        Command exportar = new ExportarPDFCommand();

        guardar.ejecutar();
        exportar.ejecutar();
    }
}
