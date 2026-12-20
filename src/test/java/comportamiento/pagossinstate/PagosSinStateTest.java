package comportamiento.pagossinstate;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

class PagosSinStateTest {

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
    void demoMuestraElRechazoDeCancelacionElReembolsoYElRechazoDeCobro() {
        new Demo().main();

        String esperada = "El pago ya se cobró. Solicita un reembolso.\n"
                + "Reembolso registrado.\n"
                + "Solo se puede cobrar un pago autorizado.\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void lasOperacionesNoPermitidasSeRechazanYConservanElEstado() {
        PagoConEnum autorizado = new PagoConEnum();
        assertEquals(
                "Solo se puede reembolsar un pago cobrado.",
                mensajeDeRechazo(autorizado::reembolsar));
        assertDoesNotThrow(autorizado::cobrar);

        PagoConEnum reembolsado = new PagoConEnum();
        reembolsado.cobrar();
        reembolsado.reembolsar();
        assertEquals(
                "Solo se puede cancelar un pago autorizado.",
                mensajeDeRechazo(reembolsado::cancelar));
        assertEquals(
                "Solo se puede cobrar un pago autorizado.",
                mensajeDeRechazo(reembolsado::cobrar));
        assertEquals(
                "Solo se puede reembolsar un pago cobrado.",
                mensajeDeRechazo(reembolsado::reembolsar));
        assertEquals(
                "Solo se puede cancelar un pago autorizado.",
                mensajeDeRechazo(reembolsado::cancelar));
        assertEquals(
                "Solo se puede cobrar un pago autorizado.",
                mensajeDeRechazo(reembolsado::cobrar));

        PagoConEnum cancelado = new PagoConEnum();
        cancelado.cancelar();
        assertEquals(
                "Solo se puede cancelar un pago autorizado.",
                mensajeDeRechazo(cancelado::cancelar));
        assertEquals(
                "Solo se puede cobrar un pago autorizado.",
                mensajeDeRechazo(cancelado::cobrar));
        assertEquals(
                "Solo se puede reembolsar un pago cobrado.",
                mensajeDeRechazo(cancelado::reembolsar));
        assertEquals(
                "Solo se puede cancelar un pago autorizado.",
                mensajeDeRechazo(cancelado::cancelar));
        assertEquals(
                "Solo se puede cobrar un pago autorizado.",
                mensajeDeRechazo(cancelado::cobrar));
    }

    private String mensajeDeRechazo(Executable operacion) {
        IllegalStateException error = assertThrows(IllegalStateException.class, operacion);
        return error.getMessage();
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
