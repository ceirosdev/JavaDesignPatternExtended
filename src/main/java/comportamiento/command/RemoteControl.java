package comportamiento.command;

// Guía. Relación con Command. En el diagrama, «llama a execute()».
public class RemoteControl {

    // Asociación con Command.
    private Command command;

    // Constructor implícito.
    public void setCommand(Command command) {
        this.command = command;
    }

    // Invocamos el método execute().
    public void pressButton() {
        command.execute();
    }
}
