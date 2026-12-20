package estructurales.AdapterBásico;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AdapterBasicoTest {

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
    void mainMuestraLasAreasYElInforme() {
        new Main().main();

        String esperada =
                "Área del círculo invocando a circuloAdaptado: 28.274333882308138\n"
                        + "Área del círculo invocando a circuloAdaptado2: 28.274333882308138\n"
                        + "Informe: Hola\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void cuadradoEsUnaFormaConAreaDeLadoAlCuadrado() {
        Cuadrado cuadrado = new Cuadrado(5);

        Forma forma = assertInstanceOf(Forma.class, cuadrado);
        assertEquals(25.0, forma.obtenerArea());
    }

    @Test
    void circuloAdapterEsUnaFormaQueDelegaEnElCirculo() {
        CirculoAdapter circuloAdapter = new CirculoAdapter(new Circulo(3));

        Forma forma = assertInstanceOf(Forma.class, circuloAdapter);
        assertEquals(28.274333882308138, forma.obtenerArea());
        assertEquals("Hola", circuloAdapter.mensaje());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
