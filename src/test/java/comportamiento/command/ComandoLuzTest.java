package comportamiento.command;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ComandoLuzTest {

    private PrintStream salidaOriginal;
    private ByteArrayOutputStream buffer;
    private PrintStream captura;

    @BeforeEach
    void capturarConsola() {
        salidaOriginal = System.out;
        buffer = new ByteArrayOutputStream();
        captura = new PrintStream(buffer, true, StandardCharsets.UTF_8);
        System.setOut(captura);
    }

    @AfterEach
    void restaurarConsola() {
        System.setOut(salidaOriginal);
        captura.close();
    }

    @Test
    void mainEnciendeYApagaLaLuz() {
        new Main().main();

        String esperada = "La luz está encendida\nLa luz está apagada\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void elComandoDeEncendidoImplementaCommandYEnciendeLaLuz() throws NoSuchMethodException {
        Light light = new Light();
        LightOnCommand comando = new LightOnCommand(light);

        assertTrue(Command.class.isInterface());
        assertEquals(void.class, Command.class.getMethod("execute").getReturnType());
        assertInstanceOf(Command.class, comando);

        comando.execute();

        assertEquals("La luz está encendida\n", salidaCapturada());
    }

    @Test
    void elComandoDeApagadoImplementaCommandYApagaLaLuz() {
        Light light = new Light();
        LightOffCommand comando = new LightOffCommand(light);

        assertInstanceOf(Command.class, comando);

        comando.execute();

        assertEquals("La luz está apagada\n", salidaCapturada());
    }

    @Test
    void elControlRemotoDelegaEnElComandoAsignado() {
        RemoteControl remote = new RemoteControl();
        AtomicInteger ejecuciones = new AtomicInteger();

        remote.setCommand(() -> ejecuciones.incrementAndGet());
        remote.pressButton();

        assertEquals(1, ejecuciones.get());
    }

    @Test
    void elControlRemotoEjecutaLosComandosDeEncendidoYApagado() {
        Light light = new Light();
        RemoteControl remote = new RemoteControl();

        remote.setCommand(new LightOnCommand(light));
        remote.pressButton();
        remote.setCommand(new LightOffCommand(light));
        remote.pressButton();

        String esperada = "La luz está encendida\nLa luz está apagada\n";
        assertEquals(esperada, salidaCapturada());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
