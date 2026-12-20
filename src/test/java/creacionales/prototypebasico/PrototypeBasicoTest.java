package creacionales.prototypebasico;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PrototypeBasicoTest {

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
    void mainOrdenadorMuestraLasDosCopiasYSoloModificaLaSegunda() {
        new MainOrdenador().main();

        String salida = salidaCapturada();
        String esperada =
                "Primer ordenador clonado:\n"
                        + "Especificaciones del ordenador de sobremesa:\n"
                        + "Procesador: Intel i5\n"
                        + " \n"
                        + "Segundo ordenador clonado:\n"
                        + "Especificaciones del ordenador de sobremesa:\n"
                        + "Procesador: Intel i5\n"
                        + " \n"
                        + "Procesador modificado:\n"
                        + "Especificaciones del ordenador de sobremesa:\n"
                        + "Procesador: Intel i9\n";
        assertEquals(esperada, salida);

        List<String> lineas = Arrays.asList(salida.split("\n", -1));
        assertEquals(" ", lineas.get(3), "La cuarta línea debe ser un espacio literal, no una línea vacía");
        assertEquals(" ", lineas.get(7), "La octava línea debe ser un espacio literal, no una línea vacía");
        assertEquals("Procesador modificado:", lineas.get(8));
    }

    @Test
    void modificarLaSegundaCopiaNoAlteraLosProcesadoresDeLaPrimeraNiDelPrototipo() {
        OrdenadorSobremesa prototipo = new OrdenadorSobremesa("Intel i5");
        OrdenadorSobremesa primera = prototipo.clonar();
        OrdenadorSobremesa segunda = prototipo.clonar();

        segunda.setProcesador("Intel i9");

        assertEquals("Intel i5", primera.getProcesador());
        assertEquals("Intel i9", segunda.getProcesador());
        assertEquals("Intel i5", prototipo.getProcesador());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
