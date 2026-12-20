package retos.impresoracompartida;

import static java.lang.IO.println;

public class Boton {

    private Accion accion;

    public void asignarAccion(Accion accion) {
        this.accion = accion;
    }

    public void pulsar() {
        if (accion == null) {
            println("No hay ninguna acción configurada para este botón.");
            return;
        }
        accion.ejecutar();
    }
}
