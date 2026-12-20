package retos.visorinformes;

public class ProxyInforme implements Informe {

    private final String nombre;
    private InformeReal informeReal;

    public ProxyInforme(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public String obtenerContenido() {
        if (informeReal == null) {
            informeReal = new InformeReal(nombre);
        }
        return informeReal.obtenerContenido();
    }
}
