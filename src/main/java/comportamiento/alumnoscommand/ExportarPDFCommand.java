package comportamiento.alumnoscommand;

import static java.lang.IO.println;

public class ExportarPDFCommand implements Command {

    @Override
    public void ejecutar() {
        println("PDF exportado");
    }
}
