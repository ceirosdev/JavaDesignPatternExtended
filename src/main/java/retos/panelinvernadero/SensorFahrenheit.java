package retos.panelinvernadero;

public class SensorFahrenheit {

    private final double lecturaFahrenheit;

    public SensorFahrenheit(double lecturaFahrenheit) {
        this.lecturaFahrenheit = lecturaFahrenheit;
    }

    public double leerFahrenheit() {
        return lecturaFahrenheit;
    }
}
