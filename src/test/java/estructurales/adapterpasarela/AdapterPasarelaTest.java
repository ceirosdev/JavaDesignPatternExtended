package estructurales.adapterpasarela;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AdapterPasarelaTest {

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
    void mainMuestraElPagoAlContadoYElPagoConBizum() {
        new Main().main();

        String esperada =
                "=== PAGO AL CONTADO ===\n"
                        + "Pago al contado de 50.0 €.\n"
                        + "\n"
                        + "=== PAGO CON BIZUM ===\n"
                        + "Bizum enviado: 75.0 €.\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void adaptadorBizumImplementaMetodoPagoYDelegaEnLaApiExterna() {
        MetodoPago pagoConBizum = new BizumAdapter(new BizumAPI());

        assertInstanceOf(MetodoPago.class, new PagoContado());
        assertInstanceOf(MetodoPago.class, pagoConBizum);

        pagoConBizum.pagar(75.0);

        String salida = salidaCapturada();
        assertEquals("Bizum enviado: 75.0 €.\n", salida);
        assertFalse(salida.contains("Pago al contado"));
    }

    @Test
    void pagoAlContadoImplementaMetodoPagoYMuestraSuPropioMensaje() {
        MetodoPago pagoAlContado = new PagoContado();

        assertInstanceOf(MetodoPago.class, pagoAlContado);

        pagoAlContado.pagar(50.0);

        assertEquals("Pago al contado de 50.0 €.\n", salidaCapturada());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
