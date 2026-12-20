package comportamiento.template2;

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

class RecetasBebidasTest {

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
    void mainMuestraLaPreparacionDeLasCuatroBebidas() {
        new Main().main();

        String esperada = "Hirviendo agua\n"
                + "Remojando el té\n"
                + "Sirviendo en la taza\n"
                + "Agregando limón\n"
                + "Hirviendo agua\n"
                + "Filtrando el café\n"
                + "Sirviendo en la taza\n"
                + "Agregando azúcar y leche\n"
                + "Hirviendo agua\n"
                + "Mojando el roiboo\n"
                + "Sirviendo en la taza\n"
                + "Agregando azúcar\n"
                + "Abriendo la botella de alcohol\n"
                + "Sirviendo con hielo y echando fanta de naranja\n"
                + "Sirviendo en la copa\n"
                + "Agregando rodaja de naranja\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void lasTresPlantillasSonAbstractasConPrepararRecetaFinal() throws NoSuchMethodException {
        for (Class<?> plantilla : List.of(BebidaConCafeina.class, BebidaSinCafeina.class,
                BebidaAlcoholica.class)) {
            assertTrue(Modifier.isAbstract(plantilla.getModifiers()));

            Method prepararReceta = plantilla.getMethod("prepararReceta");
            assertTrue(Modifier.isFinal(prepararReceta.getModifiers()));
            assertEquals(plantilla, prepararReceta.getDeclaringClass());
            assertEquals(void.class, prepararReceta.getReturnType());
            assertEquals(0, prepararReceta.getParameterCount());
        }
    }

    @Test
    void lasSubclasesExtiendenSuPlantillaEImplementanLosPasosVariables() throws NoSuchMethodException {
        assertEquals(BebidaConCafeina.class, Te.class.getSuperclass());
        assertEquals(BebidaConCafeina.class, Cafe.class.getSuperclass());
        assertEquals(BebidaSinCafeina.class, Roiboo.class.getSuperclass());
        assertEquals(BebidaAlcoholica.class, BrugalNaranja.class.getSuperclass());

        for (Class<?> bebida : List.of(Te.class, Cafe.class, Roiboo.class, BrugalNaranja.class)) {
            assertFalse(Modifier.isAbstract(bebida.getModifiers()));
            for (String paso : List.of("preparar", "agregarCondimentos")) {
                Method metodo = bebida.getDeclaredMethod(paso);
                assertFalse(Modifier.isAbstract(metodo.getModifiers()));
                assertEquals(bebida, metodo.getDeclaringClass());
                assertEquals(void.class, metodo.getReturnType());
            }
        }
    }

    @Test
    void laPlantillaAlcoholicaConcretaAbrirYServirYDejaPasosAbstractos()
            throws NoSuchMethodException {
        Method abriendoBotella = BebidaAlcoholica.class.getMethod("abriendoBotella");
        assertFalse(Modifier.isAbstract(abriendoBotella.getModifiers()));
        assertEquals(void.class, abriendoBotella.getReturnType());

        Method servirEnCopa = BebidaAlcoholica.class.getMethod("servirEnCopa");
        assertFalse(Modifier.isAbstract(servirEnCopa.getModifiers()));
        assertEquals(void.class, servirEnCopa.getReturnType());

        Method preparar = BebidaAlcoholica.class.getDeclaredMethod("preparar");
        assertTrue(Modifier.isAbstract(preparar.getModifiers()));
        assertEquals(void.class, preparar.getReturnType());

        Method agregarCondimentos = BebidaAlcoholica.class.getDeclaredMethod("agregarCondimentos");
        assertTrue(Modifier.isAbstract(agregarCondimentos.getModifiers()));
        assertEquals(void.class, agregarCondimentos.getReturnType());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
