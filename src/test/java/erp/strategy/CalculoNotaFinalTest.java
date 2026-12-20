package erp.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import erp.builder.CursoBuilder;
import erp.cursos.Curso;
import erp.factory.UsuarioFactory;
import erp.usuarios.Profesor;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CalculoNotaFinalTest {

    private static Curso crearCurso() {
        Profesor luis = (Profesor) UsuarioFactory.crearUsuario("profesor", "Luis");
        return new CursoBuilder()
                .setTitulo("Programación Java")
                .setProfesor(luis)
                .setDuracion(40)
                .setPrecio(120)
                .setDescripcion("Curso de Java 26")
                .build();
    }

    private static String formatear(double nota) {
        return String.format(Locale.ROOT, "%.1f", nota);
    }

    @Test
    void calculaLaNotaFinalConLasTresEstrategiasYFormatoDeUnDecimal() {
        Curso curso = crearCurso();

        curso.setStrategy(new CalculoExamenes());
        double notaExamenes = curso.calcularNotaFinal(8.0, 9.0, 7.0);
        curso.setStrategy(new CalculoProyectoFinal());
        double notaProyecto = curso.calcularNotaFinal(8.0, 9.0, 7.0);
        curso.setStrategy(new CalculoEvaluacionContinua());
        double notaContinua = curso.calcularNotaFinal(8.0, 9.0, 7.0);

        assertEquals("8.0", formatear(notaExamenes));
        assertEquals(8.0, notaExamenes, 1e-9);
        assertEquals("9.0", formatear(notaProyecto));
        assertEquals(9.0, notaProyecto, 1e-9);
        assertEquals("8.2", formatear(notaContinua));
        assertEquals(8.2, notaContinua, 1e-9);
    }

    @Test
    void lasTresEstrategiasImplementanElContratoComunDeCalculo() {
        assertInstanceOf(EstrategiaCalculo.class, new CalculoExamenes());
        assertInstanceOf(EstrategiaCalculo.class, new CalculoProyectoFinal());
        assertInstanceOf(EstrategiaCalculo.class, new CalculoEvaluacionContinua());
    }

    @Test
    void aceptaLasNotasLimiteCeroYDiezEnLasTresEstrategias() {
        Curso curso = crearCurso();
        List<EstrategiaCalculo> estrategias = Arrays.asList(
                new CalculoExamenes(),
                new CalculoProyectoFinal(),
                new CalculoEvaluacionContinua());

        for (EstrategiaCalculo estrategia : estrategias) {
            curso.setStrategy(estrategia);

            assertEquals("0.0", formatear(curso.calcularNotaFinal(0.0, 0.0, 0.0)));
            assertEquals("10.0", formatear(curso.calcularNotaFinal(10.0, 10.0, 10.0)));
        }
    }

    @Test
    void rechazaNotasNoFinitasOMenoresQueCeroOMayoresQueDiez() {
        Curso curso = crearCurso();
        curso.setStrategy(new CalculoEvaluacionContinua());
        List<Double> notasInvalidas = Arrays.asList(
                Double.NaN,
                Double.POSITIVE_INFINITY,
                Double.NEGATIVE_INFINITY,
                -0.1,
                10.1);

        for (double notaInvalida : notasInvalidas) {
            IllegalArgumentException enExamen = assertThrows(IllegalArgumentException.class,
                    () -> curso.calcularNotaFinal(notaInvalida, 9.0, 7.0));
            IllegalArgumentException enProyecto = assertThrows(IllegalArgumentException.class,
                    () -> curso.calcularNotaFinal(8.0, notaInvalida, 7.0));
            IllegalArgumentException enPracticas = assertThrows(IllegalArgumentException.class,
                    () -> curso.calcularNotaFinal(8.0, 9.0, notaInvalida));

            assertEquals("La nota debe estar entre 0 y 10.", enExamen.getMessage());
            assertEquals("La nota debe estar entre 0 y 10.", enProyecto.getMessage());
            assertEquals("La nota debe estar entre 0 y 10.", enPracticas.getMessage());
        }
    }

    @Test
    void rechazaEstrategiaNula() {
        Curso curso = crearCurso();

        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                () -> curso.setStrategy(null));

        assertEquals("La estrategia de cálculo no puede ser nula.", excepcion.getMessage());
    }

    @Test
    void rechazaElCalculoCuandoElCursoNoTieneEstrategia() {
        Curso curso = crearCurso();

        IllegalStateException excepcion = assertThrows(IllegalStateException.class,
                () -> curso.calcularNotaFinal(8.0, 9.0, 7.0));

        assertEquals("El curso no tiene estrategia de cálculo.", excepcion.getMessage());
    }

    @Test
    void usaLasNotasRecibidasPorParametrosSinAlmacenarlasEnElCurso() {
        Curso curso = crearCurso();
        curso.setStrategy(new CalculoEvaluacionContinua());

        assertEquals("8.2", formatear(curso.calcularNotaFinal(8.0, 9.0, 7.0)));
        assertEquals("6.0", formatear(curso.calcularNotaFinal(5.0, 5.0, 10.0)));

        curso.setStrategy(new CalculoExamenes());
        assertEquals("4.0", formatear(curso.calcularNotaFinal(4.0, 9.0, 7.0)));
    }

    @Test
    void cambiarDeEstrategiaNoModificaLosDatosDelCurso() {
        Curso curso = crearCurso();

        curso.setStrategy(new CalculoExamenes());
        curso.setStrategy(new CalculoProyectoFinal());
        curso.setStrategy(new CalculoEvaluacionContinua());

        assertEquals("Programación Java", curso.getTitulo());
        assertEquals("Luis", curso.getProfesor().getNombre());
        assertEquals(40, curso.getDuracion());
        assertEquals(120, curso.getPrecio());
        assertEquals("Curso de Java 26", curso.getDescripcion());
    }
}
