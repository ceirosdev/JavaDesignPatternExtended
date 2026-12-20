package erp.facade;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import erp.builder.CursoBuilder;
import erp.cursos.Curso;
import erp.factory.UsuarioFactory;
import erp.matriculas.Matricula;
import erp.usuarios.Alumno;
import erp.usuarios.Profesor;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MatriculaFacadeTest {

    private static final Profesor LUIS = (Profesor) UsuarioFactory.crearUsuario("profesor", "Luis");
    private static final String SALIDA_ALTA = "[INFO] Alumno matriculado.\n"
            + "Estado de la matrícula: Pendiente\n";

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
    void realizarMatriculaCreaLaMatriculaEnPendienteEImprimeLogYEstado() {
        Alumno ana = crearAlumno("Ana");
        Curso curso = crearCurso();

        Matricula matricula = new MatriculaFacade(ana, curso).realizarMatricula();

        assertNotNull(matricula);
        String estado = matricula.getEstado();
        assertEquals("Pendiente", estado);
        assertTrue(curso.estaMatriculado(ana));
        assertEquals(SALIDA_ALTA, salidaCapturada());
    }

    @Test
    void rechazaMatriculaDuplicadaConFachadaNuevaSinImprimirDeNuevo() {
        Alumno ana = crearAlumno("Ana");
        Curso curso = crearCurso();
        new MatriculaFacade(ana, curso).realizarMatricula();
        limpiarSalida();

        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                () -> new MatriculaFacade(ana, curso).realizarMatricula());

        assertEquals("El alumno ya está matriculado en este curso.", excepcion.getMessage());
        assertTrue(curso.estaMatriculado(ana));
        assertEquals("", salidaCapturada());
    }

    @Test
    void rechazaMatriculaDuplicadaAlReutilizarLaMismaFachada() {
        Alumno ana = crearAlumno("Ana");
        Curso curso = crearCurso();
        MatriculaFacade facade = new MatriculaFacade(ana, curso);
        facade.realizarMatricula();
        limpiarSalida();

        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                facade::realizarMatricula);

        assertEquals("El alumno ya está matriculado en este curso.", excepcion.getMessage());
        assertTrue(curso.estaMatriculado(ana));
        assertEquals("", salidaCapturada());
    }

    @Test
    void detectaDuplicadoPorIdentidadYNoPorNombre() {
        Alumno ana = crearAlumno("Ana");
        Alumno otraAna = crearAlumno("Ana");
        Curso curso = crearCurso();
        new MatriculaFacade(ana, curso).realizarMatricula();
        limpiarSalida();

        Matricula matricula = new MatriculaFacade(otraAna, curso).realizarMatricula();

        assertEquals("Pendiente", matricula.getEstado());
        assertTrue(curso.estaMatriculado(ana));
        assertTrue(curso.estaMatriculado(otraAna));
        assertEquals(SALIDA_ALTA, salidaCapturada());
    }

    @Test
    void rechazaAlumnoNuloConMensajeExactoSinImprimirNada() {
        Curso curso = crearCurso();

        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                () -> new MatriculaFacade(null, curso).realizarMatricula());

        assertEquals("El alumno no existe.", excepcion.getMessage());
        assertEquals("", salidaCapturada());
    }

    @Test
    void rechazaCursoNuloConMensajeExactoSinImprimirNada() {
        Alumno ana = crearAlumno("Ana");

        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                () -> new MatriculaFacade(ana, null).realizarMatricula());

        assertEquals("El curso no existe.", excepcion.getMessage());
        assertEquals("", salidaCapturada());
    }

    @Test
    void unAltaFallidaNoDejaEstadoResidualYUnaFachadaNuevaValidaRealizaElAlta() {
        Alumno ana = crearAlumno("Ana");
        Alumno carlos = crearAlumno("Carlos");
        Curso curso = crearCurso();

        assertThrows(IllegalArgumentException.class,
                () -> new MatriculaFacade(null, curso).realizarMatricula());
        assertEquals("", salidaCapturada());

        new MatriculaFacade(ana, curso).realizarMatricula();
        limpiarSalida();

        assertThrows(IllegalArgumentException.class,
                () -> new MatriculaFacade(ana, curso).realizarMatricula());
        assertEquals("", salidaCapturada());

        Matricula matriculaCarlos = new MatriculaFacade(carlos, curso).realizarMatricula();

        assertEquals("Pendiente", matriculaCarlos.getEstado());
        assertTrue(curso.estaMatriculado(ana));
        assertTrue(curso.estaMatriculado(carlos));
        assertEquals(SALIDA_ALTA, salidaCapturada());
    }

    @Test
    void laFachadaNoTieneMetodosMutadoresDeAlumnoOCurso() throws Exception {
        Constructor<MatriculaFacade> constructor =
                MatriculaFacade.class.getConstructor(Alumno.class, Curso.class);
        assertEquals(2, constructor.getParameterCount());

        boolean tieneMutadores = Arrays.stream(MatriculaFacade.class.getDeclaredMethods())
                .filter(metodo -> !metodo.isSynthetic())
                .anyMatch(metodo -> metodo.getName().startsWith("set")
                        || !metodo.getName().equals("realizarMatricula"));
        boolean todosLosCamposSonFinales = Arrays.stream(MatriculaFacade.class.getDeclaredFields())
                .allMatch(campo -> Modifier.isFinal(campo.getModifiers()));

        assertFalse(tieneMutadores);
        assertTrue(todosLosCamposSonFinales);
    }

    private Alumno crearAlumno(String nombre) {
        return (Alumno) UsuarioFactory.crearUsuario("alumno", nombre);
    }

    private Curso crearCurso() {
        return new CursoBuilder()
                .setTitulo("Programación Java")
                .setProfesor(LUIS)
                .setDuracion(40)
                .setPrecio(120)
                .setDescripcion("Curso de Java 26")
                .build();
    }

    private void limpiarSalida() {
        captura.flush();
        buffer.reset();
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
