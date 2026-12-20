package estructurales.packscomposite;

import static java.lang.IO.println;

// Producto individual (hoja del patrón).
public class Articulo implements Producto {

    private String nombre;
    private double precio;

    public Articulo(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    @Override
    public double obtenerPrecio() {
        return precio;
    }

    @Override
    public void mostrar() {
        println(nombre + " -> " + precio + " €");
    }
}
