package estructurales.adapter;

// Paso 1: Define la interfaz TemperatureConverter
// Guía. Contrato que comparten los tipos que implementan TemperatureConverter.
interface TemperatureConverter {
    double convertCelsiusToFahrenheit(double celsius);
}
