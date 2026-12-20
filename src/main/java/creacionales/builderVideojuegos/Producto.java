package creacionales.builderVideojuegos;

import static java.lang.IO.println;

// Clase Producto
class Producto {

    private String nombre;
    private String descripcion;
    private double precio;
    private String fabricante;
    private int stock;
    private String talla;

    // Definimos el constructor
    public Producto(
            String nombre, String descripcion, double precio, String fabricante, int stock, String talla) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.fabricante = fabricante;
        this.stock = stock;
        this.talla = talla;
    }

    // Definimos los getters
    public int getStock() {
        return stock;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    public String getFabricante() {
        return fabricante;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    // Método para imprimir los detalles del producto
    public void imprimirDetalles() {
        println("Nombre: " + nombre);
        println("Descripción: " + descripcion);
        println("Precio: " + precio);
        println("Fabricante: " + fabricante);
        println("Existencias: " + stock);
        println("Talla: " + talla);
    }
}
