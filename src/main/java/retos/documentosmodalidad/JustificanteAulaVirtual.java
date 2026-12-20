package retos.documentosmodalidad;

import static java.lang.IO.println;

public class JustificanteAulaVirtual implements Documento {

    @Override
    public void imprimir() {
        println("Justificante con acceso al aula virtual");
    }
}
