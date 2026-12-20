package erp.decorator;

import static java.lang.IO.println;

import erp.certificados.Certificado;

// Decorador que añade la firma digital al certificado envuelto.
public class FirmaDigitalDecorator extends DecoradorCertificado {

    public FirmaDigitalDecorator(Certificado envuelto) {
        super(envuelto);
    }

    @Override
    public void mostrar() {
        super.mostrar();
        println("Firma digital");
    }
}
