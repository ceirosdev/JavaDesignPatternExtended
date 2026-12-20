package erp.logs;

import static java.lang.IO.println;

// Logger único compartido por todos los módulos del ERP para centralizar el registro.
public class Logger {

    private static final Logger INSTANCIA = new Logger();

    private Logger() {
    }

    public static Logger getInstancia() {
        return INSTANCIA;
    }

    public void log(String mensaje) {
        if (mensaje == null || mensaje.isBlank()) {
            throw new IllegalArgumentException("El mensaje de log no puede estar vacío.");
        }
        println("[INFO] " + mensaje);
    }
}
