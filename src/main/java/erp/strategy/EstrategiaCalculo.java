package erp.strategy;

// Contrato común de las estrategias de cálculo de la nota final de un curso.
public interface EstrategiaCalculo {

    double calcular(double examen, double proyectoFinal, double practicas);
}
