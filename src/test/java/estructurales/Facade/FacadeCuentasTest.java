package estructurales.Facade;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FacadeCuentasTest {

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
    void mainMuestraLasOperacionesDeLasTresCuentasAtravesDeLaFachada() {
        new Main().main();

        String esperada =
                "Ingreso de 1000.0 en la cuenta de ahorro.\n"
                        + "Retirada de 200.0 de la cuenta de ahorro.\n"
                        + "Ingreso de 500.0 en la cuenta corriente.\n"
                        + "Retirada de 100.0 de la cuenta corriente.\n"
                        + "Compra de inversión por valor de 300.0.\n"
                        + "Venta de inversión por valor de 150.0.\n";
        assertEquals(esperada, salidaCapturada());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
