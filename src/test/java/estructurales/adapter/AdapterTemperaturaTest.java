package estructurales.adapter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AdapterTemperaturaTest {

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
    void mainMuestraLaTemperaturaEnCelsiusYEnFahrenheit() {
        new Main().main();

        String esperada =
                "La temperatura en grados Celsius es: 25.0\n"
                        + "La temperatura en grados Fahrenheit es: 77.0\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void adaptadorLeeElValorAlmacenadoEIgnoraElArgumento() {
        CelsiusTemperature celsiusTemperature = new CelsiusTemperature(25);
        TemperatureAdapter adaptador = new TemperatureAdapter(celsiusTemperature);

        assertEquals(25.0, celsiusTemperature.getValue());
        assertEquals(77.0, adaptador.convertCelsiusToFahrenheit(0.0));
    }

    @Test
    void conversorAplicaLaFormulaDeCelsiusAFahrenheit() {
        CelsiusToFahrenheitConverter conversor = new CelsiusToFahrenheitConverter();

        assertEquals(32.0, conversor.convertCelsiusToFahrenheit(0.0));
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
