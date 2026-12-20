package retos.transportepedidos;

public class EnvioNormal implements EstrategiaEnvio {

    @Override
    public int calcular(int pesoKg) {
        return 300 + 50 * pesoKg;
    }
}
