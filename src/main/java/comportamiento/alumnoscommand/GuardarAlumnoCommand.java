package comportamiento.alumnoscommand;

import static java.lang.IO.println;

public class GuardarAlumnoCommand implements Command {

    @Override
    public void ejecutar() {
        println("Alumno guardado");
    }
}
