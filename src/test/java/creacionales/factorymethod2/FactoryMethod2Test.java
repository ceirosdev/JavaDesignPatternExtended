package creacionales.factorymethod2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FactoryMethod2Test {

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
    void factoryMethod1MuestraVentasYPrecios() {
        new FactoryMethod1().main();

        String esperada =
                "Venta de electrodoméstico.\n"
                + "El electrodoméstico vale 1000 euros.\n"
                + "Venta de ropa.\n"
                + "La ropa vale 300 euros.\n"
                + "Venta de vehículo.\n"
                + "El vehículo vale 50000 euros.\n"
                + "Venta de ordenadores.\n"
                + "El ordenador vale 800 euros.\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void factoryMethod2MuestraProfesorYAlumno() {
        new FactoryMethod2().main();

        String esperada = "El profesor da clases.\n" + "El alumno asiste a clase.\n";
        assertEquals(esperada, salidaCapturada());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
