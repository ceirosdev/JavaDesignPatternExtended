package retos.documentosmodalidad;

import static java.lang.IO.println;

public class ConfirmacionOnline implements Documento {

    @Override
    public void imprimir() {
        println("Confirmación online");
    }
}
