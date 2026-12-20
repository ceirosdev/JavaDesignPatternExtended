package erp.decorator;

import static java.lang.IO.println;

import erp.certificados.Certificado;

// Decorador que añade el logo de la academia al certificado envuelto.
public class LogoDecorator extends DecoradorCertificado {

    public LogoDecorator(Certificado envuelto) {
        super(envuelto);
    }

    @Override
    public void mostrar() {
        super.mostrar();
        println("Logo de la academia");
    }
}
