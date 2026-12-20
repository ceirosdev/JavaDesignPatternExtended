package estructurales.comprafacade;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CompraFacadeTest {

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
    void mainMuestraLaCompraRealizadaMedianteLaFachada() {
        new Main().main();

        String esperada =
                "Stock comprobado.\n"
                        + "Pago realizado.\n"
                        + "Factura generada.\n"
                        + "Envío preparado.\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void realizarCompraCoordinaLosSubsistemasEnOrden() {
        new CompraFacade().realizarCompra();

        String esperada =
                "Stock comprobado.\n"
                        + "Pago realizado.\n"
                        + "Factura generada.\n"
                        + "Envío preparado.\n";
        assertEquals(esperada, salidaCapturada());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
