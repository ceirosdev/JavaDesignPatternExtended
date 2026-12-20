package comportamiento.pagosstate;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

class PagosStateTest {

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
    void estadoPagoDeclaraOperacionesPorDefectoYLosCuatroEstadosLaImplementan() throws Exception {
        assertTrue(EstadoPago.class.isInterface());
        Method cobrar = EstadoPago.class.getDeclaredMethod("cobrar", PagoConState.class);
        Method cancelar = EstadoPago.class.getDeclaredMethod("cancelar", PagoConState.class);
        Method reembolsar = EstadoPago.class.getDeclaredMethod("reembolsar", PagoConState.class);
        assertTrue(cobrar.isDefault());
        assertTrue(cancelar.isDefault());
        assertTrue(reembolsar.isDefault());
        assertTrue(EstadoPago.class.isAssignableFrom(Autorizado.class));
        assertTrue(EstadoPago.class.isAssignableFrom(Cobrado.class));
        assertTrue(EstadoPago.class.isAssignableFrom(Cancelado.class));
        assertTrue(EstadoPago.class.isAssignableFrom(Reembolsado.class));

        EstadoPago estadoPorDefecto = new EstadoPago() {};
        PagoConState pago = new PagoConState();
        assertEquals(
                "Solo se puede cobrar un pago autorizado.",
                mensajeDeRechazo(() -> estadoPorDefecto.cobrar(pago)));
        assertEquals(
                "Solo se puede cancelar un pago autorizado.",
                mensajeDeRechazo(() -> estadoPorDefecto.cancelar(pago)));
        assertEquals(
                "Solo se puede reembolsar un pago cobrado.",
                mensajeDeRechazo(() -> estadoPorDefecto.reembolsar(pago)));
    }

    @Test
    void losRechazosPorDefectoConservanElEstadoAutorizado() {
        PagoConState autorizado = new PagoConState();
        assertEquals(
                "Solo se puede reembolsar un pago cobrado.",
                mensajeDeRechazo(autorizado::reembolsar));
        assertEquals(
                "Solo se puede reembolsar un pago cobrado.",
                mensajeDeRechazo(autorizado::reembolsar));
        assertDoesNotThrow(autorizado::cobrar);
        assertEquals(
                "El pago ya se cobró. Solicita un reembolso.",
                mensajeDeRechazo(autorizado::cancelar));
    }

    @Test
    void losRechazosPorDefectoConservanElEstadoReembolsado() {
        PagoConState reembolsado = new PagoConState();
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
    }

    @Test
    void losRechazosPorDefectoConservanElEstadoCancelado() {
        PagoConState cancelado = new PagoConState();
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
