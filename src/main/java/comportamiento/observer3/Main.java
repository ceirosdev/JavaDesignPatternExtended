package comportamiento.observer3;

public class Main {

    // Guía. Localizar dónde se aplica el límite y qué ocurre si se supera.
    void main() {
        // Crear el sensor de temperatura.
        SensorTemperatura sensor = new SensorTemperatura();

        // Crear usuarios y agregarlos como observadores.
        Usuario cenec = new Usuario(30); // Establecemos el umbral.
        sensor.agregarObservador(cenec);

        // Simular cambios en la temperatura.
        sensor.setTemperatura(80); // Añadimos la temperatura.
    }
}
