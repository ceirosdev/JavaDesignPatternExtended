package retos.transportepedidos;

public class EnvioRapido implements EstrategiaEnvio {

    @Override
    public int calcular(int pesoKg) {
        return 600 + 80 * pesoKg;
    }
}
