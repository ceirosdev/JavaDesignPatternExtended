package retos.panelinvernadero;

import static java.lang.IO.println;

public class Main {

    // Patrón Adapter: adapta el sensor de otro equipo, que solo ofrece Fahrenheit y no
    // se modifica, al contrato en Celsius que espera el panel; el adaptador es la única
    // clase que conoce la fórmula de conversión.
    void main() {
        SensorFahrenheit sensor68 = new SensorFahrenheit(68);
        double fahrenheit68 = sensor68.leerFahrenheit();
        PanelCelsius panel68 = new AdaptadorFahrenheitCelsius(sensor68);
        double celsius68 = panel68.obtenerTemperaturaCelsius();
        println((int) fahrenheit68 + " °F produce " + celsius68 + " °C");

        SensorFahrenheit sensor14 = new SensorFahrenheit(14);
        double fahrenheit14 = sensor14.leerFahrenheit();
        PanelCelsius panel14 = new AdaptadorFahrenheitCelsius(sensor14);
        double celsius14 = panel14.obtenerTemperaturaCelsius();
        println((int) fahrenheit14 + " °F produce " + celsius14 + " °C");
    }
}
