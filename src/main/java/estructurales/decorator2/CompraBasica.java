package estructurales.decorator2;

// Guía. Relación con Compra. En el diagrama, «implementan».
class CompraBasica implements Compra {
    private String contenido;

    public CompraBasica(String contenido) {
        this.contenido = contenido;
    }

    @Override
    public String obtenerContenido() {
        return contenido;
    }
}
