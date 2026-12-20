package comportamiento.observer3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AvisoTemperaturaTest {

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
    void mainAvisaSiLaTemperaturaSuperaElUmbral() {
        new Main().main();

        String esperada = "¡Alerta! La temperatura ha superado el umbral de 30.0 grados.\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void usuarioNoAvisaSiLaTemperaturaEsIgualAlUmbral() {
        Usuario usuario = new Usuario(30);

        usuario.actualizar(30);

        assertEquals("", salidaCapturada());
    }

    @Test
    void sensorNoAvisaSiLaTemperaturaNoSuperaElUmbral() {
        SensorTemperatura sensor = new SensorTemperatura();
        Usuario usuario = new Usuario(30);

        sensor.agregarObservador(usuario);
        sensor.setTemperatura(30);

        assertEquals("", salidaCapturada());
    }

    @Test
    void eliminarObservadorDetieneLasNotificaciones() {
        SensorTemperatura sensor = new SensorTemperatura();
        Usuario usuario = new Usuario(30);

        sensor.agregarObservador(usuario);
        sensor.eliminarObservador(usuario);
        sensor.setTemperatura(80);

        assertEquals("", salidaCapturada());
    }

    @Test
    void observerDeclaraActualizarYUsuarioLoImplementa() throws NoSuchMethodException {
        Method metodo = Observer.class.getMethod("actualizar", double.class);

        assertEquals(void.class, metodo.getReturnType());
        assertTrue(Observer.class.isInterface());
        assertTrue(Observer.class.isAssignableFrom(Usuario.class));
    }

    @Test
    void sensorTemperaturaExponeAgregarYEliminarObservador() throws NoSuchMethodException {
        Method agregar = SensorTemperatura.class.getMethod("agregarObservador", Observer.class);
        Method eliminar = SensorTemperatura.class.getMethod("eliminarObservador", Observer.class);

        assertEquals(void.class, agregar.getReturnType());
        assertEquals(void.class, eliminar.getReturnType());
    }

    @Test
    void sensorTemperaturaNotificaLaTemperaturaMedianteActualizar() {
        SensorTemperatura sensor = new SensorTemperatura();
        double[] temperaturaRecibida = {Double.NaN};
        Observer observador = temperatura -> temperaturaRecibida[0] = temperatura;

        sensor.agregarObservador(observador);
        sensor.setTemperatura(80);

        assertEquals(80.0, temperaturaRecibida[0]);
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
