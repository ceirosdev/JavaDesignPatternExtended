package creacionales.prototypebasico;

import static java.lang.IO.println;

// Implementación concreta de Prototype para un ordenador de sobremesa
// Guía. Relación con Ordenador. En el diagrama, «implementa».
class OrdenadorSobremesa implements Ordenador {
    private String procesador;

    public OrdenadorSobremesa(String procesador) {
        this.procesador = procesador;
    }

    // Constructor de copia para clonar el ordenador de sobremesa
    public OrdenadorSobremesa(OrdenadorSobremesa otroOrdenador) {
        this.procesador = otroOrdenador.procesador;
    }

    @Override
    public OrdenadorSobremesa clonar() {
        return new OrdenadorSobremesa(this);
    }

    @Override
    public void especificaciones() {
        println("Especificaciones del ordenador de sobremesa:");
        println("Procesador: " + getProcesador());
    }

    public String getProcesador() {
        return procesador;
    }

    public void setProcesador(String procesador) {
        this.procesador = procesador;
    }
}
