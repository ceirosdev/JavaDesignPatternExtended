package estructurales.packssinpatron;

public class Main {

    void main() {
        Articulo raton = new Articulo("Ratón", 20);
        Articulo teclado = new Articulo("Teclado", 30);
        Articulo monitor = new Articulo("Monitor", 150);

        PackProductos pack = new PackProductos("Pack Oficina");

        pack.agregarArticulo(raton);
        pack.agregarArticulo(teclado);
        pack.agregarArticulo(monitor);

        pack.mostrar();
    }
}
