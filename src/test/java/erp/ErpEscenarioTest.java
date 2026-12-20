package erp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ErpEscenarioTest {

    private static final List<String> SALIDA_PRINCIPAL = List.of(
            "Usuario creado: Alumno Ana",
            "Usuario creado: Profesor Luis",
            "Usuario creado: Administrador Marta",
            "Usuario creado: Alumno Carlos",
            "Curso creado: Programación Java",
            "[INFO] Alumno matriculado.",
            "Estado de la matrícula: Pendiente",
            "Estado de la matrícula: Pagada",
            "Estado de la matrícula: Activa",
            "Estado de la matrícula: Finalizada",
            "Email enviado",
            "Auditoría registrada",
            "Dashboard actualizado",
            "Certificado de Ana: Programación Java",
            "Firma digital",
            "Código QR",
            "Acceso denegado",
            "[INFO] Informe generado.");

    private static final List<String> SALIDA_ADICIONAL = List.of(
            "Nota final con exámenes: 8.0",
            "Nota final con proyecto final: 9.0",
            "Nota final con evaluación continua: 8.2",
            "Certificado de Ana: Programación Java",
            "Logo de la academia",
            "[INFO] Curso cerrado.",
            "[INFO] PDF exportado.",
            "El rol debe ser «alumno», «profesor» o «administrador».",
            "El título no puede estar vacío.",
            "El precio no puede ser negativo.",
            "El alumno ya está matriculado en este curso.",
            "Solo se puede pagar una matrícula pendiente.",
            "La nota debe estar entre 0 y 10.");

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
    void elEscenarioFinalMuestraLosPasosEnElOrdenFijado() {
        List<String> lineas = ejecutarMain();

        assertEquals(SALIDA_PRINCIPAL, lineas.subList(0, SALIDA_PRINCIPAL.size()));
    }

    @Test
    void losCasosAdicionalesYRechazosMuestranLaSalidaExactaSinAbortar() {
        List<String> lineas = ejecutarMain();
        List<String> esperadas = new ArrayList<>(SALIDA_PRINCIPAL);
        esperadas.addAll(SALIDA_ADICIONAL);

        assertEquals(esperadas, lineas);
        assertEquals(SALIDA_ADICIONAL,
                lineas.subList(SALIDA_PRINCIPAL.size(), lineas.size()));
    }

    private List<String> ejecutarMain() {
        new Main().main();
        return lineasCapturadas();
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
