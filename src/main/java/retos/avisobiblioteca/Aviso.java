package retos.avisobiblioteca;

public final class Aviso {

    private final String asunto;
    private final String canal;
    private final int prioridad;

    Aviso(String asunto, String canal, int prioridad) {
        this.asunto = asunto;
        this.canal = canal;
        this.prioridad = prioridad;
    }

    @Override
    public String toString() {
        return asunto + " / " + canal + " / " + prioridad;
    }
}
