package estructurales.packscomposite;

public class Main {

    void main() {
        Articulo raton = new Articulo("Ratón", 20);
        Articulo teclado = new Articulo("Teclado", 30);
        Articulo monitor = new Articulo("Monitor", 150);
        Articulo webcam = new Articulo("Webcam", 50);

        PackProductos packOficina = new PackProductos("Pack Oficina");
        packOficina.agregar(raton);
        packOficina.agregar(teclado);
        packOficina.agregar(monitor);

        PackProductos packStreaming = new PackProductos("Pack Streaming");
        packStreaming.agregar(webcam);

        PackProductos packInformatica = new PackProductos("Pack Informática");
        packInformatica.agregar(packOficina);
        packInformatica.agregar(packStreaming);

        packInformatica.mostrar();
    }
}
