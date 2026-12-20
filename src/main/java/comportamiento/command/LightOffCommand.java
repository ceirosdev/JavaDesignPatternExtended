package comportamiento.command;

// Comando concreto para apagar la luz
// Guía. Relación con Command. En el diagrama, «implementan».
public class LightOffCommand implements Command {

    // Asociación con Light para poder usar on() y off().
    private Light light;

    // Constructor.
    public LightOffCommand(Light light) {
        this.light = light;
    }

    // Sobrescribe el método execute() de Command.
    @Override
    public void execute() {
        light.off();
    }
}
