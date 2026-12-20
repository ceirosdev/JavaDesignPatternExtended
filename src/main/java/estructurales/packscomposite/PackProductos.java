package estructurales.packscomposite;

import static java.lang.IO.println;

import java.util.ArrayList;

// Compuesto (Composite): puede contener cualquier Producto, artículos o incluso otros packs.
public class PackProductos implements Producto {

    private String nombre;

    private ArrayList<Producto> productos = new ArrayList<>();

    public PackProductos(String nombre) {
        this.nombre = nombre;
    }

    public void agregar(Producto producto) {
        productos.add(producto);
    }

    @Override
    public double obtenerPrecio() {
        double total = 0;

        for (Producto producto : productos) {
            total += producto.obtenerPrecio();
        }

        return total;
    }

    @Override
    public void mostrar() {
        println("Pack: " + nombre);

        for (Producto producto : productos) {
            producto.mostrar();
        }

        println("Total: " + obtenerPrecio() + " €");
    }
}
