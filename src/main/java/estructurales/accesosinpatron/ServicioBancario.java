package estructurales.accesosinpatron;

import static java.lang.IO.println;

public class ServicioBancario {
    public void consultarSaldo(String usuario, String password) {
        if (usuario.equals("admin") && password.equals("1234")) {
            println("Saldo: 1500 €");
        } else {
            println("Credenciales incorrectas.");
        }
    }
}
