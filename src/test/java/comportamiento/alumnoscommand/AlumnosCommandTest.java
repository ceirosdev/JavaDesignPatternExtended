package comportamiento.alumnoscommand;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AlumnosCommandTest {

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
    void mainEjecutaLosComandosYImprimeAlumnoGuardadoYPdfExportado() {
        new Main().main();

        String esperada = "Alumno guardado\nPDF exportado\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void commandDeclaraElMetodoEjecutar() throws NoSuchMethodException {
        Method metodo = Command.class.getMethod("ejecutar");

        assertEquals(void.class, metodo.getReturnType());
        assertTrue(Modifier.isPublic(metodo.getModifiers()));
        assertTrue(Modifier.isAbstract(metodo.getModifiers()));
    }

    @Test
    void guardarAlumnoCommandImplementaCommandEImprimeAlumnoGuardado() {
        Command comando = new GuardarAlumnoCommand();

        assertTrue(comando instanceof Command);

        comando.ejecutar();

        assertEquals("Alumno guardado\n", salidaCapturada());
    }

    @Test
    void exportarPdfCommandImplementaCommandEImprimePdfExportado() {
        Command comando = new ExportarPDFCommand();

        assertTrue(comando instanceof Command);

        comando.ejecutar();

        assertEquals("PDF exportado\n", salidaCapturada());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
