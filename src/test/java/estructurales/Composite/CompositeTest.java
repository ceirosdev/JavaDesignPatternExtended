package estructurales.Composite;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CompositeTest {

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
    void mainMuestraElDirectorioYSusArchivos() {
        new Main().main();

        String esperada =
                "Directorio: mi_directorio\n"
                        + "Archivo: archivo1.txt\n"
                        + "Archivo: archivo2.txt\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void unDirectorioPuedeContenerOtroDirectorioYMostrarSuContenidoEnOrden() {
        Directorio exterior = new Directorio("directorio_exterior");
        Directorio hijo = new Directorio("subdirectorio");
        Archivo archivo = new Archivo("documento.txt");

        assertInstanceOf(Componente.class, exterior);
        assertInstanceOf(Componente.class, hijo);

        Componente hijoComoComponente = hijo;
        exterior.agregar(hijoComoComponente);
        hijo.agregar(archivo);

        exterior.mostrar();

        String esperada =
                "Directorio: directorio_exterior\n"
                        + "Directorio: subdirectorio\n"
                        + "Archivo: documento.txt\n";
        assertEquals(esperada, salidaCapturada());
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
