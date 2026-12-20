package comportamiento.strategy2;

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

class EstrategiaPagoTresMetodosTest {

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
    void mainPagaConTarjetaConPayPalYConBitcoin() {
        new Main().main();

        String esperada = "Pagando 100.0 con tarjeta de crédito: 0000 0000 0000 0000\n"
                + "Pagando 50.0 usando PayPal: alumno@example.com\n"
                + "Pagando 150.0 usando Bitcoin: dato-demo\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void lasTresEstrategiasImplementanElContratoPaymentStrategy() throws NoSuchMethodException {
        CreditCardPayment credito = new CreditCardPayment("0000 0000 0000 0000", "12/30", "000");
        PayPalPayment paypal = new PayPalPayment("alumno@example.com", "dato-demo");
        BitcoinPayment bitcoin = new BitcoinPayment("dato-demo");

        assertTrue(PaymentStrategy.class.isInterface());
        assertEquals(void.class, PaymentStrategy.class.getMethod("pay", double.class).getReturnType());
        assertInstanceOf(PaymentStrategy.class, credito);
        assertInstanceOf(PaymentStrategy.class, paypal);
        assertInstanceOf(PaymentStrategy.class, bitcoin);
    }

    @Test
    void elContextoDePagoDelegaEnLaEstrategiaRecibida() {
        AtomicReference<Double> importeRecibido = new AtomicReference<>();
        PaymentStrategy estrategia = importe -> importeRecibido.set(importe);
        PaymentContext contexto = new PaymentContext(estrategia);

        contexto.pay(25.0);

        assertEquals(25.0, importeRecibido.get());
    }

    @Test
    void bitcoinPaymentMuestraElMensajeEsperado() {
        new BitcoinPayment("dato-demo").pay(150.0);

        assertEquals("Pagando 150.0 usando Bitcoin: dato-demo\n", salidaCapturada());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
