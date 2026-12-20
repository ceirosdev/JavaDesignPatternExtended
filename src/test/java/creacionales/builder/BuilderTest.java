package creacionales.builder;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BuilderTest {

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
    void mainBuilderMuestraLasTresPizzas() {
        new MainBuilder().main();

        String esperada =
                "Pizza: Masa-gruesa, Salsa-tomate con orégano, Relleno-piña, jamón y queso, Tamaño-pequeña\n"
                        + "Pizza: Masa-supergruesa, Salsa-barbacoa, Relleno-carne buena de verdad, Tamaño-extra familiar\n"
                        + "Pizza: Masa-muy fina, Salsa-boloñesa, Relleno-verduras de todo tipo, Tamaño-familiar\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void pizzaAsignaSizeEnElConstructor() {
        new Pizza("Fina", "Tomate", "Queso", "mediana").mostrar();

        String esperada = "Pizza: Masa-Fina, Salsa-Tomate, Relleno-Queso, Tamaño-mediana\n";
        assertEquals(esperada, salidaCapturada());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
