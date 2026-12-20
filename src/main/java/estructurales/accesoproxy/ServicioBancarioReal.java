package estructurales.accesoproxy;

import static java.lang.IO.println;

public class ServicioBancarioReal implements Servicio {
    @Override
    public void consultarSaldo(String usuario, String password) {
        println("Saldo: 1500 €");
    }
}
