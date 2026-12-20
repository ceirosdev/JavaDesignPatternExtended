package creacionales.prototype;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PrototypeTest {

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
    void mainOrdenadorMuestraLasCopiasYLosDatosDeHardware() {
        new MainOrdenador().main();

        String salida = salidaCapturada();
        String esperada =
                "Primer ordenador clonado:\n"
                        + "Especificaciones del ordenador de sobremesa:\n"
                        + "Procesador: Intel i5\n"
                        + " \n"
                        + "Segundo ordenador clonado:\n"
                        + "Especificaciones del ordenador de sobremesa:\n"
                        + "Procesador: Intel i5\n"
                        + " \n"
                        + "Segundo ordenador clonado modificado:\n"
                        + "Especificaciones del ordenador de sobremesa:\n"
                        + "Procesador: Intel i5\n"
                        + " \n"
                        + "Tercer ordenador clonado:\n"
                        + "Especificaciones del ordenador de sobremesa:\n"
                        + "Procesador: Intel i5\n"
                        + "RAM: 8 GB\n"
                        + "Almacenamiento: 512 GB\n"
                        + "Placa: Gigabyte 360fx\n"
                        + "Color: verde\n";
        assertEquals(esperada, salida);

        List<String> lineas = Arrays.asList(salida.split("\n", -1));
        assertEquals(" ", lineas.get(3), "La cuarta línea debe ser un espacio literal, no una línea vacía");
        assertEquals(" ", lineas.get(7), "La octava línea debe ser un espacio literal, no una línea vacía");
        assertEquals(" ", lineas.get(11), "La duodécima línea debe ser un espacio literal, no una línea vacía");
        assertEquals("Placa: Gigabyte 360fx", lineas.get(17));
        assertEquals("Color: verde", lineas.get(18));
    }

    @Test
    void mainPrototypeMuestraElServidorYLasDosReplicas() {
        new MainPrototype().main();

        String salida = salidaCapturada();
        String esperada =
                "SERVIDOR PRINCIPAL\n"
                        + "Servidor: mysql-principal, Puerto: 3306, Usuario: admin, Contraseña: 1234\n"
                        + "\n"
                        + "RÉPLICA 1\n"
                        + "Servidor: mysql-replica-1, Puerto: 467, Usuario: admin, Contraseña: 1234\n"
                        + "\n"
                        + "RÉPLICA 2\n"
                        + "Servidor: mysql-replica-2, Puerto: 345, Usuario: admin, Contraseña: 1234\n";
        assertEquals(esperada, salida);

        List<String> lineas = Arrays.asList(salida.split("\n", -1));
        assertEquals("", lineas.get(2), "La tercera línea debe estar vacía (println() sin argumentos)");
        assertEquals("", lineas.get(5), "La sexta línea debe estar vacía (println() sin argumentos)");
    }

    @Test
    void cloneDevuelveUnObjetoDistintoConLosMismosValoresYAislado() {
        ConfiguracionBD original =
                new ConfiguracionBD("mysql-principal", 3306, "admin", "1234");

        ConfiguracionBD copia = original.clone();

        assertNotSame(original, copia);
        assertEquals("mysql-principal", copia.getHost());
        assertEquals(3306, copia.getPuerto());
        assertEquals("admin", copia.getUsuario());
        assertEquals("1234", copia.getPassword());

        copia.setHost("mysql-replica-1");
        copia.setPuerto(467);
        assertEquals("mysql-principal", original.getHost());
        assertEquals(3306, original.getPuerto());

        original.setHost("mysql-otro");
        original.setPuerto(9999);
        assertEquals("mysql-replica-1", copia.getHost());
        assertEquals(467, copia.getPuerto());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
