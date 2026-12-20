package estructurales.packscomposite;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PacksCompositeTest {

    private PrintStream salidaOriginal;
    private ByteArrayOutputStream buffer;
    private PrintStream captura;

    @BeforeEach
    void capturarConsola() {
        salidaOriginal = System.out;
        buffer = new ByteArrayOutputStream();
        captura = new PrintStream(buffer, true, StandardCharsets.UTF_8);
        System.setOut(captura);
    }

    @AfterEach
    void restaurarConsola() {
        System.setOut(salidaOriginal);
        captura.close();
    }

    @Test
    void mainMuestraElPackInformaticaConSusPacksAnidadosYPreciosTotales() {
        new Main().main();

        String esperada =
                "Pack: Pack Informática\n"
                        + "Pack: Pack Oficina\n"
                        + "Ratón -> 20.0 €\n"
                        + "Teclado -> 30.0 €\n"
                        + "Monitor -> 150.0 €\n"
                        + "Total: 200.0 €\n"
                        + "Pack: Pack Streaming\n"
                        + "Webcam -> 50.0 €\n"
                        + "Total: 50.0 €\n"
                        + "Total: 250.0 €\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void articuloYPackImplementanProductoYElPackAceptaOtroPack() throws NoSuchMethodException {
        Articulo raton = new Articulo("Ratón", 20.0);
        PackProductos packOficina = new PackProductos("Pack Oficina");
        PackProductos packInformatica = new PackProductos("Pack Informática");

        assertInstanceOf(Producto.class, raton);
        assertInstanceOf(Producto.class, packOficina);

        Method agregar = PackProductos.class.getMethod("agregar", Producto.class);
        assertEquals(Producto.class, agregar.getParameterTypes()[0]);

        packOficina.agregar(raton);
        packInformatica.agregar(packOficina);
        assertEquals(20.0, packInformatica.obtenerPrecio());
    }

    @Test
    void elPackSumaLosPreciosDeSusArticulosYPacksAnidados() {
        Articulo raton = new Articulo("Ratón", 20.0);
        Articulo teclado = new Articulo("Teclado", 30.0);
        Articulo monitor = new Articulo("Monitor", 150.0);
        Articulo webcam = new Articulo("Webcam", 50.0);

        PackProductos packOficina = new PackProductos("Pack Oficina");
        packOficina.agregar(raton);
        packOficina.agregar(teclado);
        packOficina.agregar(monitor);

        PackProductos packStreaming = new PackProductos("Pack Streaming");
        packStreaming.agregar(webcam);

        PackProductos packInformatica = new PackProductos("Pack Informática");
        packInformatica.agregar(packOficina);
        packInformatica.agregar(packStreaming);

        assertEquals(50.0, packStreaming.obtenerPrecio());
        assertEquals(200.0, packOficina.obtenerPrecio());
        assertEquals(250.0, packInformatica.obtenerPrecio());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
