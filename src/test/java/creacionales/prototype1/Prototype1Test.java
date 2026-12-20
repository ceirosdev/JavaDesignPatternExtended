package creacionales.prototype1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class Prototype1Test {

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
    void mainPersonaMuestraElOriginalYElClonTrasModificarlo()
            throws CloneNotSupportedException {
        new MainPersona().main();

        String salida = salidaCapturada();
        String esperada =
                "Persona original: Juan\n"
                        + "Persona clonada: Juan\n"
                        + "Persona original después de modificar el clon: Juan\n"
                        + "Persona clonada después de modificarla: Pedro\n";
        assertEquals(esperada, salida);
    }

    @Test
    void cloneDevuelveUnObjetoDistintoYCambiarElClonNoAlteraElOriginal()
            throws CloneNotSupportedException {
        Persona original = new Persona("Juan");

        Persona clon = (Persona) original.clone();

        assertNotSame(original, clon);
        assertEquals("Juan", original.getNombre());
        assertEquals("Juan", clon.getNombre());

        clon.setNombre("Pedro");

        assertEquals("Juan", original.getNombre());
        assertEquals("Pedro", clon.getNombre());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
