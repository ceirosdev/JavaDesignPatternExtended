package retos.documentosmodalidad;

import static java.lang.IO.println;

public class ConfirmacionPresencial implements Documento {

    @Override
    public void imprimir() {
        println("Confirmación presencial");
    }
}
