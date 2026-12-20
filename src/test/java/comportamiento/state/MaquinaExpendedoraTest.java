package comportamiento.state;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MaquinaExpendedoraTest {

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
    void mainMuestraLaCompraLaDevolucionYLaPulsacionSinMoneda() {
        new Main().main();

        String esperada = "Moneda insertada.\n"
                + "Botón presionado.\n"
                + "Artículo dispensado.\n"
                + "Moneda insertada.\n"
                + "Moneda devuelta.\n"
                + "Inserte una moneda primero.\n"
                + "Inserte una moneda primero.\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void laSecuenciaDeTransicionesYOperacionesMuestraLosMensajesEsperados() {
        MaquinaExpendedora maquina = new MaquinaExpendedora();

        maquina.devolverMoneda();
        maquina.insertarMoneda();
        maquina.insertarMoneda();
        maquina.presionarBoton();
        maquina.presionarBoton();
        maquina.getEstadoConMoneda().dispensar();

        Estado dispensando = maquina.getEstadoDispensando();
        dispensando.insertarMoneda();
        dispensando.devolverMoneda();
        dispensando.presionarBoton();
        dispensando.dispensar();

        maquina.presionarBoton();

        String esperada = "No hay moneda para devolver.\n"
                + "Moneda insertada.\n"
                + "Ya hay una moneda insertada.\n"
                + "Botón presionado.\n"
                + "Artículo dispensado.\n"
                + "Inserte una moneda primero.\n"
                + "Inserte una moneda primero.\n"
                + "No se ha dispensado ningún artículo.\n"
                + "Espere a que termine la dispensación.\n"
                + "No se puede devolver la moneda mientras se está dispensando.\n"
                + "Ya se está dispensando.\n"
                + "Artículo dispensado.\n"
                + "Inserte una moneda primero.\n"
                + "Inserte una moneda primero.\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void losTresEstadosImplementanElContratoEstado() {
        assertTrue(Estado.class.isInterface());
        assertTrue(Estado.class.isAssignableFrom(EstadoSinMoneda.class));
        assertTrue(Estado.class.isAssignableFrom(EstadoConMoneda.class));
        assertTrue(Estado.class.isAssignableFrom(EstadoDispensando.class));
    }

    @Test
    void elContratoEstadoDeclaraLasCuatroOperaciones() throws NoSuchMethodException {
        assertEquals(void.class, Estado.class.getMethod("insertarMoneda").getReturnType());
        assertEquals(void.class, Estado.class.getMethod("devolverMoneda").getReturnType());
        assertEquals(void.class, Estado.class.getMethod("presionarBoton").getReturnType());
        assertEquals(void.class, Estado.class.getMethod("dispensar").getReturnType());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
