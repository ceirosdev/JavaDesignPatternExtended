package creacionales.prototype;

import static java.lang.IO.println;

// Implementación concreta de Prototype para un ordenador de sobremesa
// Guía. Relación con Ordenador. En el diagrama, «implementan».
class OrdenadorSobremesa2 implements Ordenador {
    private String procesador;
    private int ram;
    int almacenamiento;
    private String placa;
    private String color;

    public OrdenadorSobremesa2(
            String procesador, int ram, int almacenamiento, String placa, String color) {
        this.procesador = procesador;
        this.ram = ram;
        this.almacenamiento = almacenamiento;
        this.placa = placa;
        this.color = color;
    }

    // Constructor de copia para clonar el ordenador de sobremesa
    public OrdenadorSobremesa2(OrdenadorSobremesa2 otroOrdenador) {
        this.procesador = otroOrdenador.procesador;
        this.ram = otroOrdenador.ram;
        this.almacenamiento = otroOrdenador.almacenamiento;
        this.placa = otroOrdenador.placa;
        this.color = otroOrdenador.color;
    }

    @Override
    public OrdenadorSobremesa2 clonar() {
        return new OrdenadorSobremesa2(this);
    }

    @Override
    public void especificaciones() {
        println("Especificaciones del ordenador de sobremesa:");
        println("Procesador: " + procesador);
        println("RAM: " + ram + " GB");
        println("Almacenamiento: " + almacenamiento + " GB");
        println("Placa: " + placa);
        println("Color: " + color);
    }
}
