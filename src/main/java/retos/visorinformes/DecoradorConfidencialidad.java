package retos.visorinformes;

public class DecoradorConfidencialidad extends DecoradorInforme {

    public DecoradorConfidencialidad(Informe informe) {
        super(informe);
    }

    @Override
    public String obtenerContenido() {
        return super.obtenerContenido() + "\nCONFIDENCIAL";
    }
}
