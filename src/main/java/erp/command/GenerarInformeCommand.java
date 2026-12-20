package erp.command;

import erp.logs.Logger;

// Comando administrativo que registra la generación de un informe en el Logger único.
public class GenerarInformeCommand implements Command {

    @Override
    public void ejecutar() {
        Logger.getInstancia().log("Informe generado.");
    }
}
