package retos.transportepedidos;

public class Pedido {

    private final int pesoKg;
    private EstrategiaEnvio estrategia;

    public Pedido(int pesoKg, EstrategiaEnvio estrategia) {
        if (pesoKg < 1) {
            throw new IllegalArgumentException("El peso debe ser al menos 1 kg.");
        }
        this.pesoKg = pesoKg;
        this.estrategia = estrategia;
    }

    public int liquidar() {
        return estrategia.calcular(pesoKg);
    }

    public void cambiarModalidad(EstrategiaEnvio estrategia) {
        this.estrategia = estrategia;
    }

    public int getPeso() {
        return pesoKg;
    }
}
