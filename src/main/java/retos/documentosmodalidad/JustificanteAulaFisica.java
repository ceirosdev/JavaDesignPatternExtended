package retos.documentosmodalidad;

import static java.lang.IO.println;

public class JustificanteAulaFisica implements Documento {

    @Override
    public void imprimir() {
        println("Justificante con aula física");
    }
}
