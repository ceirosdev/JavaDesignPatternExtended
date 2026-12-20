package comportamiento.strategy3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EstrategiaPagoContextoTest {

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
    void mainPagaConTarjetaYConPayPal() {
        new Main().main();

        String esperada = "Pagando 100.0 con tarjeta de crédito: 0000 0000 0000 0000\n"
                + "Pagando 50.0 usando PayPal: alumno@example.com\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void lasDosEstrategiasImplementanElContratoEstrategiaPago() throws NoSuchMethodException {
        PagoCredito credito = new PagoCredito("0000 0000 0000 0000", "12/30", "000");
        PagoPayPal paypal = new PagoPayPal("alumno@example.com", "dato-demo");

        assertTrue(EstrategiaPago.class.isInterface());
        assertEquals(void.class, EstrategiaPago.class.getMethod("pago", double.class).getReturnType());
        assertInstanceOf(EstrategiaPago.class, credito);
        assertInstanceOf(EstrategiaPago.class, paypal);
    }

    @Test
    void elContextoDePagoDelegaEnLaEstrategiaRecibida() {
        AtomicReference<Double> importeRecibido = new AtomicReference<>();
        EstrategiaPago estrategia = importe -> importeRecibido.set(importe);
        PaymentContext contexto = new PaymentContext(estrategia);

        contexto.pay(25.0);

        assertEquals(25.0, importeRecibido.get());
    }

    @Test
    void elContextoDePagoConCadaEstrategiaMuestraLosMensajesEsperados() {
        PaymentContext contexto = new PaymentContext(new PagoCredito("0000 0000 0000 0000", "12/30", "000"));
        contexto.pay(100.0);

        contexto = new PaymentContext(new PagoPayPal("alumno@example.com", "dato-demo"));
        contexto.pay(50.0);

        String esperada = "Pagando 100.0 con tarjeta de crédito: 0000 0000 0000 0000\n"
                + "Pagando 50.0 usando PayPal: alumno@example.com\n";
        assertEquals(esperada, salidaCapturada());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
