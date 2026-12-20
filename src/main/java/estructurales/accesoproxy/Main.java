package estructurales.accesoproxy;

public class Main {
    void main() {
        Servicio servicio = new ProxyServicioBancario();
        servicio.consultarSaldo("admin", "1234");
    }
}
