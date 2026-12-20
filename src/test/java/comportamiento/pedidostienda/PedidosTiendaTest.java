package comportamiento.pedidostienda;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PedidosTiendaTest {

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
    void mainMuestraElProcesoDePedidoFisicoYDigital() {
        new Main().main();

        String esperada = "PEDIDO FÍSICO\n"
                + "Comprobando stock...\n"
                + "Procesando pago...\n"
                + "Empaquetando producto...\n"
                + "Enviando paquete...\n"
                + "Enviando confirmación al cliente\n"
                + "\n"
                + "PEDIDO DIGITAL\n"
                + "Comprobando licencia...\n"
                + "Procesando pago...\n"
                + "Generando clave de licencia...\n"
                + "Enviando enlace de descarga...\n"
                + "Enviando confirmación al cliente\n";
        String salida = salidaCapturada();
        assertEquals(esperada, salida);

        String[] lineas = salida.split("\n", -1);
        assertEquals("", lineas[6]);
        assertEquals("PEDIDO DIGITAL", lineas[7]);
    }

    @Test
    void laPlantillaPedidoDefineLaSecuenciaYLosPasosFijosYVariables()
            throws NoSuchMethodException {
        assertTrue(Modifier.isAbstract(Pedido.class.getModifiers()));

        Method procesarPedido = Pedido.class.getMethod("procesarPedido");
        assertTrue(Modifier.isFinal(procesarPedido.getModifiers()));
        assertEquals(Pedido.class, procesarPedido.getDeclaringClass());
        assertEquals(void.class, procesarPedido.getReturnType());
        assertEquals(0, procesarPedido.getParameterCount());

        for (String paso : List.of("comprobarDisponibilidad", "prepararProducto",
                "entregarProducto")) {
            Method metodo = Pedido.class.getDeclaredMethod(paso);
            assertTrue(Modifier.isAbstract(metodo.getModifiers()));
            assertEquals(Pedido.class, metodo.getDeclaringClass());
            assertEquals(void.class, metodo.getReturnType());
            assertEquals(0, metodo.getParameterCount());
        }

        for (String paso : List.of("procesarPago", "enviarConfirmacion")) {
            Method metodo = Pedido.class.getDeclaredMethod(paso);
            assertFalse(Modifier.isAbstract(metodo.getModifiers()));
            assertEquals(Pedido.class, metodo.getDeclaringClass());
            assertEquals(void.class, metodo.getReturnType());
            assertEquals(0, metodo.getParameterCount());
        }
    }

    @Test
    void pedidoFisicoYDigitalExtiendenPedidoSinSobrescribirLaPlantilla()
            throws NoSuchMethodException {
        for (Class<?> pedido : List.of(PedidoFisico.class, PedidoDigital.class)) {
            assertEquals(Pedido.class, pedido.getSuperclass());
            assertFalse(Modifier.isAbstract(pedido.getModifiers()));

            for (String metodo : List.of("procesarPedido", "procesarPago", "enviarConfirmacion")) {
                assertTrue(Arrays.stream(pedido.getDeclaredMethods())
                        .noneMatch(m -> m.getName().equals(metodo)),
                        pedido.getSimpleName() + " no debe sobrescribir " + metodo);
            }

            for (String paso : List.of("comprobarDisponibilidad", "prepararProducto",
                    "entregarProducto")) {
                Method metodo = pedido.getDeclaredMethod(paso);
                assertFalse(Modifier.isAbstract(metodo.getModifiers()));
                assertEquals(pedido, metodo.getDeclaringClass());
                assertEquals(void.class, metodo.getReturnType());
                assertEquals(0, metodo.getParameterCount());
            }
        }
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
