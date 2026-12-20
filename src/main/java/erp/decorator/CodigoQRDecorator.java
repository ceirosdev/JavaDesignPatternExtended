package erp.decorator;

import static java.lang.IO.println;

import erp.certificados.Certificado;

// Decorador que añade el código QR al certificado envuelto.
public class CodigoQRDecorator extends DecoradorCertificado {

    public CodigoQRDecorator(Certificado envuelto) {
        super(envuelto);
    }

    @Override
    public void mostrar() {
        super.mostrar();
        println("Código QR");
    }
}
