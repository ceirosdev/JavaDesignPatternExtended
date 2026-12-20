package creacionales.abstractfactory;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AbstractFactoryTest {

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
    void abstractfactory1MuestraLasOchoPiezasDeLasDosFamilias() {
        new abstractfactory1().main();

        String esperada =
                "Esta es una silla moderna.\n"
                + "Este es un sofá moderno.\n"
                + "Esta es una mesa moderna.\n"
                + "Esta es una lámpara moderna.\n"
                + "Esta es una silla victoriana.\n"
                + "Este es un sofá victoriano.\n"
                + "Esta es una mesa victoriana.\n"
                + "Esta es una lámpara victoriana.\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void abstractfactory2MuestraLasSeisPiezasDeLasDosFamilias() {
        new abstractfactory2().main();

        String esperada =
                "Esta es una silla moderna.\n"
                + "Este es un sofá moderno.\n"
                + "Esta es una mesa moderna.\n"
                + "Esta es una silla victoriana.\n"
                + "Este es un sofá victoriano.\n"
                + "Esta es una mesa victoriana.\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void abstractfactory3MuestraLasTresRamasDeFp() {
        new abstractfactory3().main();

        String esperada =
                "Este profesor es de la rama sanitaria.\n"
                + "Este alumno es de la rama sanitaria.\n"
                + "Este profesor es de la rama informática.\n"
                + "Este alumno es de la rama informática.\n"
                + "Este profesor es de la rama administrativa.\n"
                + "Este alumno es de la rama administrativa.\n";
        assertEquals(esperada, salidaCapturada());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
