package estructurales.accesosinpatron;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AccesoBancarioSinProxyTest {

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
    void mainMuestraElSaldoConCredencialesCorrectas() {
        new Main().main();

        assertEquals("Saldo: 1500 €\n", salidaCapturada());
    }

    @Test
    void consultarSaldoRechazaCredencialesIncorrectas() {
        try {
            new ServicioBancario().consultarSaldo("admin", "otra");
        } finally {
            System.setOut(salidaOriginal);
        }

        String salida = salidaCapturada();
        assertEquals("Credenciales incorrectas.\n", salida);
        assertFalse(salida.contains("Saldo: 1500 €"));
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
