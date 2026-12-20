package creacionales.builderVideojuegos;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BuilderVideojuegosTest {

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
    void builderMain1MuestraLaFichaDeProducto() {
        new BuilderMain1().main();

        String esperada =
                "Nombre: Camiseta\n"
                        + "Descripción: Camiseta de Star Trek\n"
                        + "Precio: 20.0\n"
                        + "Fabricante: Microsoft\n"
                        + "Existencias: 30\n"
                        + "Talla: L\n";
        assertEquals(esperada, salidaCapturada());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
