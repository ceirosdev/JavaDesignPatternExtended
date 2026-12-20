package estructurales.adapterpasarela;

import static java.lang.IO.println;

// Simula una librería externa. Observa que no tiene el método pagar(); utiliza enviarDinero().
public class BizumAPI {

    public void enviarDinero(double importe) {
        println("Bizum enviado: " + importe + " €.");
    }
}
