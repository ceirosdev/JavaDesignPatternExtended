package retos.avisobiblioteca;

public class AvisoBuilder {

    private static final String CANAL_POR_DEFECTO = "correo";
    private static final int PRIORIDAD_POR_DEFECTO = 1;

    private String asunto;
    private String canal = CANAL_POR_DEFECTO;
    private int prioridad = PRIORIDAD_POR_DEFECTO;

    public AvisoBuilder asunto(String asunto) {
        this.asunto = asunto;
        return this;
    }

    public AvisoBuilder canal(String canal) {
        this.canal = canal;
        return this;
    }

    public AvisoBuilder prioridad(int prioridad) {
        this.prioridad = prioridad;
        return this;
    }

    public Aviso construir() {
        if (asunto == null || asunto.isBlank()) {
            throw new IllegalArgumentException("El asunto no puede estar vacío.");
        }
        if (prioridad < 1 || prioridad > 3) {
            throw new IllegalArgumentException("La prioridad debe estar entre 1 y 3.");
        }

        Aviso aviso = new Aviso(asunto, canal, prioridad);
        asunto = null;
        canal = CANAL_POR_DEFECTO;
        prioridad = PRIORIDAD_POR_DEFECTO;
        return aviso;
    }
}
