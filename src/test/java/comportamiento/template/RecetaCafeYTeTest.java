package comportamiento.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RecetaCafeYTeTest {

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
    void mainMuestraLaPreparacionDeTeYDeCafe() {
        new Main().main();

        String esperada = "Hirviendo agua\n"
                + "Remojando el té\n"
                + "Sirviendo en la taza\n"
                + "Agregando limón\n"
                + "Hirviendo agua\n"
                + "Filtrando el café\n"
                + "Sirviendo en la taza\n"
                + "Agregando azúcar y leche\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void laPlantillaDefineLaSecuenciaYLosPasosFijosYVariables() throws NoSuchMethodException {
        assertTrue(Modifier.isAbstract(BebidaConCafeina.class.getModifiers()));

        Method prepararReceta = BebidaConCafeina.class.getMethod("prepararReceta");
        assertTrue(Modifier.isFinal(prepararReceta.getModifiers()));
        assertEquals(BebidaConCafeina.class, prepararReceta.getDeclaringClass());
        assertEquals(void.class, prepararReceta.getReturnType());
        assertEquals(0, prepararReceta.getParameterCount());

        Method hervirAgua = BebidaConCafeina.class.getMethod("hervirAgua");
        assertFalse(Modifier.isAbstract(hervirAgua.getModifiers()));
        assertEquals(void.class, hervirAgua.getReturnType());

        Method servirEnTaza = BebidaConCafeina.class.getMethod("servirEnTaza");
        assertFalse(Modifier.isAbstract(servirEnTaza.getModifiers()));
        assertEquals(void.class, servirEnTaza.getReturnType());

        Method preparar = BebidaConCafeina.class.getDeclaredMethod("preparar");
        assertTrue(Modifier.isAbstract(preparar.getModifiers()));
        assertEquals(void.class, preparar.getReturnType());

        Method agregarCondimentos = BebidaConCafeina.class.getDeclaredMethod("agregarCondimentos");
        assertTrue(Modifier.isAbstract(agregarCondimentos.getModifiers()));
        assertEquals(void.class, agregarCondimentos.getReturnType());
    }

    @Test
    void teYCafeExtiendenLaPlantillaEImplementanLosPasosVariables() throws NoSuchMethodException {
        for (Class<?> bebida : List.of(Te.class, Cafe.class)) {
            assertEquals(BebidaConCafeina.class, bebida.getSuperclass());
            assertFalse(Modifier.isAbstract(bebida.getModifiers()));
            for (String paso : List.of("preparar", "agregarCondimentos")) {
                Method metodo = bebida.getDeclaredMethod(paso);
                assertFalse(Modifier.isAbstract(metodo.getModifiers()));
                assertEquals(bebida, metodo.getDeclaringClass());
                assertEquals(void.class, metodo.getReturnType());
            }
        }
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
