package estructurales.packssinpatron;

import static java.lang.IO.println;

import java.util.ArrayList;

// Un pack solo puede contener artículos.
public class PackProductos {

    private String nombre;

    private ArrayList<Articulo> articulos = new ArrayList<>();

    public PackProductos(String nombre) {
        this.nombre = nombre;
    }

    public void agregarArticulo(Articulo articulo) {
        articulos.add(articulo);
    }

    public double calcularPrecio() {
        double total = 0;

        for (Articulo articulo : articulos) {
            total += articulo.getPrecio();
        }

        return total;
    }

    public void mostrar() {
        println("Pack: " + nombre);

        for (Articulo articulo : articulos) {
            println(articulo.getNombre() + " -> " + articulo.getPrecio() + " €");
        }

        println("Total: " + calcularPrecio() + " €");
    }
}
