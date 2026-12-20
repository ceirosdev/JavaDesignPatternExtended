package erp.strategy;

// Estrategia que usa como nota final únicamente la nota del proyecto final.
public class CalculoProyectoFinal implements EstrategiaCalculo {

    @Override
    public double calcular(double examen, double proyectoFinal, double practicas) {
        return proyectoFinal;
    }
}
