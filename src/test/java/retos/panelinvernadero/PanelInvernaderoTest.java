package retos.panelinvernadero;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;

class PanelInvernaderoTest {

    @Test
    void mainMuestraLasLecturasEnFahrenheitYSuConversionACelsius() {
        PrintStream salidaOriginal = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream captura = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            try {
                System.setOut(captura);
                new Main().main();
            } finally {
                System.setOut(salidaOriginal);
            }
            captura.flush();
        }
        String salida = buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
        String esperada = String.join("\n", List.of(
                "68 °F produce 20.0 °C",
                "14 °F produce -10.0 °C")) + "\n";

        assertEquals(esperada, salida);
    }

    @Test
    void elAdaptadorImplementaElContratoCelsiusYDelegaEnElSensorSinModificarlo() {
        assertTrue(PanelCelsius.class.isInterface());
        assertTrue(PanelCelsius.class.isAssignableFrom(AdaptadorFahrenheitCelsius.class));

        SensorFahrenheit sensor68 = new SensorFahrenheit(68);
        PanelCelsius panel68 = new AdaptadorFahrenheitCelsius(sensor68);
        assertEquals(20.0, panel68.obtenerTemperaturaCelsius());
        assertEquals(68.0, sensor68.leerFahrenheit());

        SensorFahrenheit sensor14 = new SensorFahrenheit(14);
        PanelCelsius panel14 = new AdaptadorFahrenheitCelsius(sensor14);
        assertEquals(-10.0, panel14.obtenerTemperaturaCelsius());
        assertEquals(14.0, sensor14.leerFahrenheit());
    }
}
