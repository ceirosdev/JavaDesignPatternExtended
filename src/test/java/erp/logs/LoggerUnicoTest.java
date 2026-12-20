package erp.logs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LoggerUnicoTest {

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
    void devuelveSiempreLaMismaInstanciaYRegistraElMensajeConPrefijo() {
        Logger primera = Logger.getInstancia();
        Logger segunda = Logger.getInstancia();

        assertNotNull(primera);
        assertSame(primera, segunda);
        primera.log("Alumno matriculado.");

        assertEquals("[INFO] Alumno matriculado.\n", salidaCapturada());
    }

    @Test
    void rechazaMensajesNulosVaciosOSoloConEspaciosSinImprimir() {
        Logger logger = Logger.getInstancia();

        IllegalArgumentException nulo = assertThrows(IllegalArgumentException.class, () -> logger.log(null));
        IllegalArgumentException vacio = assertThrows(IllegalArgumentException.class, () -> logger.log(""));
        IllegalArgumentException espacios = assertThrows(IllegalArgumentException.class, () -> logger.log("   "));

        assertEquals("El mensaje de log no puede estar vacío.", nulo.getMessage());
        assertEquals("El mensaje de log no puede estar vacío.", vacio.getMessage());
        assertEquals("El mensaje de log no puede estar vacío.", espacios.getMessage());
        assertEquals("", salidaCapturada());
    }

    @Test
    void declaraSuConstructorComoPrivado() {
        Constructor<?>[] constructores = Logger.class.getDeclaredConstructors();

        assertTrue(constructores.length > 0);
        for (Constructor<?> constructor : constructores) {
            assertTrue(Modifier.isPrivate(constructor.getModifiers()));
        }
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
