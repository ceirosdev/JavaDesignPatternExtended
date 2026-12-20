package erp.decorator;

import erp.certificados.Certificado;

// Decorador base que envuelve un certificado y delega en él al mostrarlo.
public abstract class DecoradorCertificado implements Certificado {

    private final Certificado envuelto;

    protected DecoradorCertificado(Certificado envuelto) {
        this.envuelto = envuelto;
    }

    @Override
    public void mostrar() {
        envuelto.mostrar();
    }
}
