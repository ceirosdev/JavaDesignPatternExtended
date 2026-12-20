package retos.impresoracompartida;

import static java.lang.IO.println;

public class ImprimirDocumento implements Accion {

    private final String documento;

    public ImprimirDocumento(String documento) {
        this.documento = documento;
    }

    @Override
    public void ejecutar() {
        println("Imprimiendo " + documento);
    }
}
