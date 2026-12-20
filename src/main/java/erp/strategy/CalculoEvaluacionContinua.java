package erp.strategy;

// Estrategia que pondera exámenes al 40 %, proyecto final al 40 % y prácticas al 20 %.
public class CalculoEvaluacionContinua implements EstrategiaCalculo {

    @Override
    public double calcular(double examen, double proyectoFinal, double practicas) {
        return 0.4 * examen + 0.4 * proyectoFinal + 0.2 * practicas;
    }
}
