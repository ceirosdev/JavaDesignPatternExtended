package retos.panelinvernadero;

public class AdaptadorFahrenheitCelsius implements PanelCelsius {

    private final SensorFahrenheit sensor;

    public AdaptadorFahrenheitCelsius(SensorFahrenheit sensor) {
        this.sensor = sensor;
    }

    @Override
    public double obtenerTemperaturaCelsius() {
        return (sensor.leerFahrenheit() - 32) * 5.0 / 9.0;
    }
}
