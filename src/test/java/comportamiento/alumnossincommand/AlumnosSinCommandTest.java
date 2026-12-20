package comportamiento.alumnossincommand;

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

class AlumnosSinCommandTest {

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
    void mainGuardaUnAlumnoYExportaUnPdf() {
        new Main().main();

        String esperada = "Alumno guardado\nPDF exportado\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void sistemaAlumnosExponeLosTresMetodosPublicos() throws NoSuchMethodException {
        assertMetodoPublico("guardarAlumno");
        assertMetodoPublico("eliminarAlumno");
        assertMetodoPublico("exportarPDF");
    }

    @Test
    void guardarAlumnoImprimeAlumnoGuardado() {
        SistemaAlumnos sistema = new SistemaAlumnos();

        sistema.guardarAlumno();

        assertEquals("Alumno guardado\n", salidaCapturada());
    }

    @Test
    void eliminarAlumnoImprimeAlumnoEliminado() {
        SistemaAlumnos sistema = new SistemaAlumnos();

        sistema.eliminarAlumno();

        assertEquals("Alumno eliminado\n", salidaCapturada());
    }

    @Test
    void exportarPdfImprimePdfExportado() {
        SistemaAlumnos sistema = new SistemaAlumnos();

        sistema.exportarPDF();

        assertEquals("PDF exportado\n", salidaCapturada());
    }

    private void assertMetodoPublico(String nombre) throws NoSuchMethodException {
        Method metodo = SistemaAlumnos.class.getMethod(nombre);
        assertTrue(Modifier.isPublic(metodo.getModifiers()));
        assertEquals(void.class, metodo.getReturnType());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
