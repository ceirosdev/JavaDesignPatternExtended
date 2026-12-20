package creacionales.singleton;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SingletonTest {

    private static final Pattern SUFIJO_IDENTIDAD = Pattern.compile("@[0-9a-f]+");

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
    void ejercicioSinSingletonMuestraDosInstanciasDiferentes() {
        new EjercicioSinSingleton().main();

        String salida = salidaCapturada();
        List<String> ids = sufijosIdentidad(salida);
        assertEquals(2, ids.size(), "Debe haber dos referencias con sufijo @<hex>");
        assertNotEquals(ids.get(0), ids.get(1), "Las dos instancias deben ser diferentes");

        String esperada =
                "¡Ejercicio sin singleton!\n"
                + "¡Ejercicio sin singleton!\n"
                + "Son instancias diferentes:\n"
                + "Instancia 1: creacionales.singleton.EjercicioSinSingleton@<hex>\n"
                + "Instancia 2: creacionales.singleton.EjercicioSinSingleton@<hex>\n";
        assertEquals(esperada, normalizarSufijos(salida));
    }

    @Test
    void singleton1MuestraLaMismaReferencia() {
        Singleton1.main();

        String salida = salidaCapturada();
        List<String> ids = sufijosIdentidad(salida);
        assertEquals(2, ids.size(), "Debe haber dos referencias con sufijo @<hex>");
        assertEquals(ids.get(0), ids.get(1), "Las dos líneas deben mostrar la misma referencia");

        String esperada =
                "¡Hola! Soy un Singleton.\n"
                + "¡Hola! Soy un Singleton.\n"
                + "Es la misma instancia:\n"
                + "Instancia 1: creacionales.singleton.Singleton1@<hex>\n"
                + "Instancia 1: creacionales.singleton.Singleton1@<hex>\n";
        assertEquals(esperada, normalizarSufijos(salida));
    }

    @Test
    void singleton1DevuelveSiempreLaMismaReferenciaYNoExponeConstructores() {
        Singleton1 primero = Singleton1.getInstance();
        Singleton1 segundo = Singleton1.getInstance();

        assertNotNull(primero);
        assertSame(primero, segundo);

        Constructor<?>[] constructores = Singleton1.class.getDeclaredConstructors();
        assertTrue(constructores.length > 0, "Singleton1 debe declarar su constructor");
        for (Constructor<?> constructor : constructores) {
            assertTrue(
                    Modifier.isPrivate(constructor.getModifiers()),
                    "Todos los constructores declarados de Singleton1 deben ser privados");
        }
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }

    private static String normalizarSufijos(String salida) {
        return SUFIJO_IDENTIDAD.matcher(salida).replaceAll("@<hex>");
    }

    private static List<String> sufijosIdentidad(String salida) {
        List<String> sufijos = new ArrayList<>();
        Matcher matcher = SUFIJO_IDENTIDAD.matcher(salida);
        while (matcher.find()) {
            sufijos.add(matcher.group().substring(1));
        }
        return sufijos;
    }
}
