package retos.avisosexistencias;

import static java.lang.IO.println;

public class PanelExistencias implements ReceptorExistencias {

    @Override
    public void actualizar(int existencias) {
        println("Panel: existencias actualizadas a " + existencias);
    }
}
