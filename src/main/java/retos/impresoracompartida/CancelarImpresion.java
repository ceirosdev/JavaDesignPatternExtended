package retos.impresoracompartida;

import static java.lang.IO.println;

public class CancelarImpresion implements Accion {

    @Override
    public void ejecutar() {
        println("Impresión cancelada");
    }
}
