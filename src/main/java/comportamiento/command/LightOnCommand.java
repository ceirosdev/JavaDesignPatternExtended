package comportamiento.command;

// Guía. Relación con Command. En el diagrama, «implementan».
public class LightOnCommand implements Command {

    private Light light;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.on();
    }
}
