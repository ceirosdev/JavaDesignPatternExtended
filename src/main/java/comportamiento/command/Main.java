package comportamiento.command;

// Cliente
public class Main {

    // Guía. Separar el botón, la petición concreta y el receptor de la operación.
    void main() {
        // Creamos el objeto Light.
        Light light = new Light();

        // 2. Creamos comandos concretos 'LightOnCommand' y 'LightOffCommand'.
        // Estos comandos reciben el objeto 'Light' para poder interactuar con él.
        Command lightOn = new LightOnCommand(light);
        Command lightOff = new LightOffCommand(light);

        // 3. Creamos el objeto 'RemoteControl', que actúa como el invocador.
        // Este objeto no conoce los detalles de lo que hace cada comando,
        // solo se encarga de ejecutar el comando que se le asigna.
        RemoteControl remote = new RemoteControl();

        // 4. Asignamos el comando 'lightOn' al control remoto y presionamos el botón.
        // Esto ejecuta el método 'execute()' del comando 'LightOnCommand',
        // el cual enciende la luz llamando al método 'on()' del objeto 'Light'.
        remote.setCommand(lightOn);
        remote.pressButton(); // La luz está encendida

        remote.setCommand(lightOff);
        remote.pressButton(); // La luz está apagada
    }
}
