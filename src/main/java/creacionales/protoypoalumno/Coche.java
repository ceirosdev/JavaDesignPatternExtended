package creacionales.protoypoalumno;

import static java.lang.IO.println;

// Guía. Relación con Vehiculo. En el diagrama, «implementa».
public class Coche implements Vehiculo {
    private String marca;
    private int anio;
    private int puertas;

    public Coche(String marca, int anio, int puertas) {
        this.marca = marca;
        this.anio = anio;
        this.puertas = puertas;
    }

    public Coche(Coche otroCoche) {
        this.marca = otroCoche.marca;
        this.anio = otroCoche.anio;
        this.puertas = otroCoche.puertas;
    }

    @Override
    public Coche clonar() {
        return new Coche(this);
    }

    @Override
    public void especificaciones() {
        println("Especificaciones del coche:");
        println("Marca: " + marca);
        println("Año: " + anio);
        println("Puertas: " + puertas);
    }
}
