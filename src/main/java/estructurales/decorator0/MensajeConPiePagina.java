package estructurales.decorator0;

// Guía. Relación con MensajeBasico. En el diagrama, «envuelve».
public class MensajeConPiePagina implements Mensaje {
    private Mensaje mensaje;
    private String piePagina;

    public MensajeConPiePagina(Mensaje mensaje, String piePagina) {
        this.mensaje = mensaje;
        this.piePagina = piePagina;
    }

    @Override
    public String obtenerContenido() {
        return piePagina + "\n" + mensaje.obtenerContenido();
    }
}
