package creacionales.builderVideojuegos;

public class BuilderMain1 {

    // Guía. Comparar dos implementaciones equivalentes en paquetes diferentes.
    void main() {
        // Usando el Builder para construir un Producto
        Producto producto =
                new ProductoBuilder()
                        .nombre("Camiseta")
                        .descripcion("Camiseta de Star Trek")
                        .precio(20.0)
                        .fabricante("Microsoft")
                        .stock(30)
                        .talla("L")
                        .build();

        // Imprimir detalles del producto
        producto.imprimirDetalles();
    }
}
