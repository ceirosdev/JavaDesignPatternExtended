package estructurales.adapterpasarela;

// Adaptador que convierte la interfaz de Bizum a la que espera la aplicación.
public class BizumAdapter implements MetodoPago {

    private BizumAPI bizum;

    public BizumAdapter(BizumAPI bizum) {
        this.bizum = bizum;
    }

    @Override
    public void pagar(double cantidad) {
        // Traducción.
        bizum.enviarDinero(cantidad);
    }
}
