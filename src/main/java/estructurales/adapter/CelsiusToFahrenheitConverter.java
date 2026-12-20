package estructurales.adapter;

// Paso 2: Implementa la clase CelsiusToFahrenheitConverter que implementa la interfaz TemperatureConverter
// Guía. Relación con TemperatureConverter. En el diagrama, «implementa».
class CelsiusToFahrenheitConverter implements TemperatureConverter {
    @Override
    public double convertCelsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }
}
