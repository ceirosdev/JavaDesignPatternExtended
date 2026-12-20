package estructurales.accesoproxy;

import static java.lang.IO.println;

public class ProxyServicioBancario implements Servicio {
    private ServicioBancarioReal real = new ServicioBancarioReal();

    @Override
    public void consultarSaldo(String usuario, String password) {
        if (usuario.equals("admin") && password.equals("1234")) {
            real.consultarSaldo(usuario, password);
        } else {
            println("Acceso denegado.");
        }
    }
}
