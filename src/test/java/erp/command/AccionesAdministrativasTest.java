package erp.command;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AccionesAdministrativasTest {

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
    void losTresComandosImplementanCommandYTienenConstructorSinArgumentos() throws Exception {
        for (Class<? extends Command> tipo : List.of(
                CerrarCursoCommand.class,
                GenerarInformeCommand.class,
                ExportarPDFCommand.class)) {
            assertTrue(Command.class.isAssignableFrom(tipo));
            Constructor<?> constructor = tipo.getConstructor();
            assertEquals(0, constructor.getParameterCount());
            assertInstanceOf(Command.class, constructor.newInstance());
        }
    }

    @Test
    void ejecutarDelContratoNoRecibeParametrosNiDevuelveValor() throws Exception {
        Method ejecutar = Command.class.getMethod("ejecutar");

        assertEquals(0, ejecutar.getParameterCount());
        assertEquals(void.class, ejecutar.getReturnType());

        for (Class<? extends Command> tipo : List.of(
                CerrarCursoCommand.class,
                GenerarInformeCommand.class,
                ExportarPDFCommand.class)) {
            Method declarado = tipo.getMethod("ejecutar");
            assertEquals(0, declarado.getParameterCount());
            assertEquals(void.class, declarado.getReturnType());
        }
    }

    @Test
    void cerrarCursoRegistraSuLogExactoSinOtroTexto() {
        Command comando = new CerrarCursoCommand();

        comando.ejecutar();

        assertEquals(List.of("[INFO] Curso cerrado."), lineasCapturadas());
    }

    @Test
    void generarInformeRegistraSuLogExactoSinOtroTexto() {
        Command comando = new GenerarInformeCommand();

        comando.ejecutar();

        assertEquals(List.of("[INFO] Informe generado."), lineasCapturadas());
    }

    @Test
    void exportarPdfRegistraSuLogExactoSinOtroTexto() {
        Command comando = new ExportarPDFCommand();

        comando.ejecutar();

        assertEquals(List.of("[INFO] PDF exportado."), lineasCapturadas());
    }

    @Test
    void cadaComandoPuedeEjecutarseATravesDelContrato() {
        List<Command> comandos = List.of(
                new CerrarCursoCommand(),
                new GenerarInformeCommand(),
                new ExportarPDFCommand());

        for (Command comando : comandos) {
            limpiarSalida();
            comando.ejecutar();
            assertEquals(1, lineasCapturadas().size());
        }
    }

    private void limpiarSalida() {
        captura.flush();
        buffer.reset();
    }

    private List<String> lineasCapturadas() {
        captura.flush();
        String salida = buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
        if (salida.isEmpty()) {
            return List.of();
        }
        String[] partes = salida.split("\n", -1);
        int numeroLineas = partes[partes.length - 1].isEmpty() ? partes.length - 1 : partes.length;
        return List.of(partes).subList(0, numeroLineas);
    }
}
