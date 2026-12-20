package retos.avisosexistencias;

import static java.lang.IO.println;

public class RegistroAuditoria implements ReceptorExistencias {

    @Override
    public void actualizar(int existencias) {
        println("Registro de auditoría: existencias actualizadas a " + existencias);
    }
}
