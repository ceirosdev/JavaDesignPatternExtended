package erp.command;

import erp.logs.Logger;

// Comando administrativo que registra el cierre de un curso en el Logger único.
public class CerrarCursoCommand implements Command {

    @Override
    public void ejecutar() {
        Logger.getInstancia().log("Curso cerrado.");
    }
}
