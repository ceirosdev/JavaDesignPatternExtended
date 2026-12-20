package creacionales.abstractfactorytema;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TemaAbstractFactoryTest {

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
    void mainMuestraLaSalidaOscuraPorDefectoYLaClaraConArgumento() {
        new Main().main(new String[0]);
        assertEquals("Botón de tema oscuro\nMenú de tema oscuro\n", salidaCapturada());

        buffer.reset();
        new Main().main(new String[] {"claro"});
        assertEquals("Botón de tema claro\nMenú de tema claro\n", salidaCapturada());
    }

    @Test
    void fabricaClaraCreaComponentesClarosYFabricaOscuraCreaComponentesOscuros() {
        FabricaTema clara = new FabricaClara();
        assertInstanceOf(BotonClaro.class, clara.crearBoton());
        assertInstanceOf(MenuClaro.class, clara.crearMenu());

        FabricaTema oscura = new FabricaOscura();
        assertInstanceOf(BotonOscuro.class, oscura.crearBoton());
        assertInstanceOf(MenuOscuro.class, oscura.crearMenu());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
