package estructurales.adapter2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AdapterDistanciaTest {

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
    void mainMuestraLaDistanciaEnKilometrosYEnMillas() {
        new Main().main();

        String esperada =
                "La distancia en kilómetros es: 10.0\n"
                        + "La distancia en millas es: 6.21371\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void adaptadorLeeElValorAlmacenadoEIgnoraElArgumento() {
        Kilometros kilometros = new Kilometros(10);
        DistanciaAdapter adaptador = new DistanciaAdapter(kilometros);

        assertEquals(10.0, kilometros.getValue());
        assertEquals(6.21371, adaptador.convertKilometrosAMillas(0.0));
    }

    @Test
    void conversorAplicaLaFormulaDeKilometrosAMillas() {
        KmAMillasConverter conversor = new KmAMillasConverter();

        assertEquals(6.21371, conversor.convertKilometrosAMillas(10.0));
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
