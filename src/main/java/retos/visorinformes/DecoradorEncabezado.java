package retos.visorinformes;

public class DecoradorEncabezado extends DecoradorInforme {

    public DecoradorEncabezado(Informe informe) {
        super(informe);
    }

    @Override
    public String obtenerContenido() {
        return "ENCABEZADO: " + getNombre() + "\n" + super.obtenerContenido();
    }
}
