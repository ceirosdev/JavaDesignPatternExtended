package creacionales.builderVideojuegos;

// Clase Builder para construir productos
// Guía. Relación con Producto. En el diagrama, «construye con build()».
class ProductoBuilder {

    private String nombre;
    private String descripcion;
    private double precio;
    private String fabricante;
    private int stock;
    private String talla;

    // Métodos para establecer los atributos del producto

    public ProductoBuilder nombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    public ProductoBuilder descripcion(String descripcion) {
        this.descripcion = descripcion;
        return this;
    }

    public ProductoBuilder precio(double precio) {
        this.precio = precio;
        return this;
    }

    public ProductoBuilder fabricante(String fabricante) {
        this.fabricante = fabricante;
        return this;
    }

    public ProductoBuilder stock(int stock) {
        this.stock = stock;
        return this;
    }

    public ProductoBuilder talla(String talla) {
        this.talla = talla;
        return this;
    }

    // Método build para construir el objeto Producto
    public Producto build() {
        return new Producto(nombre, descripcion, precio, fabricante, stock, talla);
    }
}
