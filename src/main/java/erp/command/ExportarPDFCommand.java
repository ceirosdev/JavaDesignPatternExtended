package erp.command;

import erp.logs.Logger;

// Comando administrativo que registra la exportación a PDF en el Logger único.
public class ExportarPDFCommand implements Command {

    @Override
    public void ejecutar() {
        Logger.getInstancia().log("PDF exportado.");
    }
}
