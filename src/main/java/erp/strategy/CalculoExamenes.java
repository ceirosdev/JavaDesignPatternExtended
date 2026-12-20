package erp.strategy;

// Estrategia que usa como nota final únicamente la nota de exámenes.
public class CalculoExamenes implements EstrategiaCalculo {

    @Override
    public double calcular(double examen, double proyectoFinal, double practicas) {
        return examen;
    }
}
