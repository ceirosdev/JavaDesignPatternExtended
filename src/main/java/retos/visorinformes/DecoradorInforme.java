package retos.visorinformes;

public abstract class DecoradorInforme implements Informe {

    protected final Informe informe;

    protected DecoradorInforme(Informe informe) {
        this.informe = informe;
    }

    @Override
    public String getNombre() {
        return informe.getNombre();
    }

    @Override
    public String obtenerContenido() {
        return informe.obtenerContenido();
    }
}
