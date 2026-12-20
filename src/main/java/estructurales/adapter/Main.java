package estructurales.adapter;

import static java.lang.IO.println;

// Paso 5: En el método main, utiliza el adaptador para convertir la temperatura de Celsius a Fahrenheit
public class Main {
    // Guía. Separar adaptación, almacenamiento de datos y conversión numérica.
    void main() {
        // Crear una temperatura en Celsius.
        double temp = 25;
        CelsiusTemperature celsiusTemp = new CelsiusTemperature(temp);

        // Crear un adaptador y pasar la temperatura en Celsius.
        TemperatureAdapter adapter = new TemperatureAdapter(celsiusTemp);

        // Utilizar el adaptador para convertir la temperatura a Fahrenheit.
        double fahrenheitTemp = adapter.convertCelsiusToFahrenheit(celsiusTemp.getValue());

        // Imprimir el resultado.
        println("La temperatura en grados Celsius es: " + temp);
        println("La temperatura en grados Fahrenheit es: " + fahrenheitTemp);
    }
}
