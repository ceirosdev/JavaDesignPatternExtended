package retos.impresoracompartida;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;

class ImpresoraCompartidaTest {

    @Test
    void mainMuestraLaImpresionLaCancelacionYElAvisoDelBotonSinConfigurar() {
        String salida = capturarSalida(() -> new Main().main());
        String esperada = String.join("\n", List.of(
                "Imprimiendo informe.pdf",
                "Impresión cancelada",
                "No hay ninguna acción configurada para este botón.")) + "\n";

        assertEquals(esperada, salida);
    }

    @Test
    void lasAccionesImplementanElContratoDeAccionEjecutableSinParametros() throws Exception {
        Accion imprimir = new ImprimirDocumento("informe.pdf");
        Accion cancelar = new CancelarImpresion();

        assertTrue(Accion.class.isInterface());
        assertTrue(Accion.class.isAssignableFrom(ImprimirDocumento.class));
        assertTrue(Accion.class.isAssignableFrom(CancelarImpresion.class));
        Method ejecutar = Accion.class.getMethod("ejecutar");
        assertEquals(void.class, ejecutar.getReturnType());
        assertEquals(0, ejecutar.getParameterCount());
        assertEquals(ImprimirDocumento.class, imprimir.getClass());
        assertEquals(CancelarImpresion.class, cancelar.getClass());
    }

    @Test
    void dosBotonesEjecutanLaAccionVigenteYElBotonSinConfigurarAvisaSinLanzarExcepcion() {
        Boton primerBoton = new Boton();
        Boton segundoBoton = new Boton();
        Accion imprimir = new ImprimirDocumento("informe.pdf");
        Accion cancelar = new CancelarImpresion();

        String salida = capturarSalida(() -> {
            primerBoton.asignarAccion(imprimir);
            primerBoton.pulsar();
            primerBoton.asignarAccion(cancelar);
            primerBoton.pulsar();
            assertDoesNotThrow(() -> segundoBoton.pulsar());
        });
        String esperada = String.join("\n", List.of(
                "Imprimiendo informe.pdf",
                "Impresión cancelada",
                "No hay ninguna acción configurada para este botón.")) + "\n";

        assertEquals(esperada, salida);
    }

    private String capturarSalida(Runnable accion) {
        PrintStream salidaOriginal = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream captura = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            try {
                System.setOut(captura);
                accion.run();
            } finally {
                System.setOut(salidaOriginal);
            }
            captura.flush();
        }
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
