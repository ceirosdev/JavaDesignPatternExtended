package estructurales.decorator;

// Guía. Relación con MensajeConEncabezado. En el diagrama, «envuelve».
class MensajeConResumen implements Mensaje {
    private Mensaje mensaje;
    private String resumen;

    public MensajeConResumen(Mensaje mensaje, String resumen) {
        this.mensaje = mensaje;
        this.resumen = resumen;
    }

    @Override
    public String obtenerContenido() {
        return resumen + "\n" + mensaje.obtenerContenido();
    }
}
