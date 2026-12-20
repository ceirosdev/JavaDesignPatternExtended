package creacionales.prototype;

import static java.lang.IO.println;

// Implementación concreta de Prototype para un ordenador de sobremesa
// Guía. Relación con Ordenador. En el diagrama, «implementan».
class OrdenadorSobremesa implements Ordenador {
    private String procesador;
    private int ram;
    int almacenamiento;
    private String placa;

    public OrdenadorSobremesa(String procesador, int ram, int almacenamiento, String placa) {
        this.procesador = procesador;
        this.ram = ram;
        this.almacenamiento = almacenamiento;
        this.placa = placa;
    }

    // Constructor de copia para clonar el ordenador de sobremesa
    public OrdenadorSobremesa(OrdenadorSobremesa otroOrdenador) {
        this.procesador = otroOrdenador.procesador;
        this.ram = otroOrdenador.ram;
        this.almacenamiento = otroOrdenador.almacenamiento;
        this.placa = otroOrdenador.placa;
    }

    @Override
    public OrdenadorSobremesa clonar() {
        return new OrdenadorSobremesa(this);
    }

    @Override
    public void especificaciones() {
        println("Especificaciones del ordenador de sobremesa:");
        println("Procesador: " + procesador);
    }
}
