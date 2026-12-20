package erp.proxy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import erp.factory.UsuarioFactory;
import erp.usuarios.Administrador;
import erp.usuarios.Alumno;
import erp.usuarios.Profesor;
import erp.usuarios.Usuario;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class NotaProxyTest {

    private static final double NOTA_ANA = 8.5;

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
    void laAlumnaPropietariaConsultaLaNotaConUnDecimal() {
        Alumno ana = crearAlumno("Ana");
        Nota notaProxy = new NotaProxy(ana, NOTA_ANA);

        notaProxy.consultar(ana);

        assertEquals(List.of("Nota de Ana: 8.5"), lineasCapturadas());
    }

    @Test
    void elProfesorPuedeConsultarLaNotaDeLaAlumna() {
        Alumno ana = crearAlumno("Ana");
        Profesor luis = (Profesor) UsuarioFactory.crearUsuario("profesor", "Luis");
        Nota notaProxy = new NotaProxy(ana, NOTA_ANA);

        notaProxy.consultar(luis);

        assertEquals(List.of("Nota de Ana: 8.5"), lineasCapturadas());
    }

    @Test
    void laAdministradoraPuedeConsultarLaNotaDeLaAlumna() {
        Alumno ana = crearAlumno("Ana");
        Administrador marta = (Administrador) UsuarioFactory.crearUsuario("administrador", "Marta");
        Nota notaProxy = new NotaProxy(ana, NOTA_ANA);

        notaProxy.consultar(marta);

        assertEquals(List.of("Nota de Ana: 8.5"), lineasCapturadas());
    }

    @Test
    void otroAlumnoRecibeAccesoDenegadoSinVerLaNota() {
        Alumno ana = crearAlumno("Ana");
        Alumno carlos = crearAlumno("Carlos");
        Nota notaProxy = new NotaProxy(ana, NOTA_ANA);

        notaProxy.consultar(carlos);

        assertEquals(List.of("Acceso denegado"), lineasCapturadas());
    }

    @Test
    void unaAlumnaDistintaConElMismoNombreRecibeAccesoDenegado() {
        Alumno ana = crearAlumno("Ana");
        Alumno otraAna = crearAlumno("Ana");
        Nota notaProxy = new NotaProxy(ana, NOTA_ANA);

        notaProxy.consultar(otraAna);

        assertEquals(List.of("Acceso denegado"), lineasCapturadas());
    }

    @Test
    void unUsuarioNuloRecibeAccesoDenegadoSinVerLaNota() {
        Alumno ana = crearAlumno("Ana");
        Nota notaProxy = new NotaProxy(ana, NOTA_ANA);
        Usuario usuarioNulo = null;

        notaProxy.consultar(usuarioNulo);

        assertEquals(List.of("Acceso denegado"), lineasCapturadas());
    }

    @Test
    void laNotaRealImprimeLaNotaFormateadaConUnDecimal() {
        Alumno ana = crearAlumno("Ana");
        Nota notaReal = new NotaReal(ana, NOTA_ANA);

        notaReal.consultar(ana);

        assertEquals(List.of("Nota de Ana: 8.5"), lineasCapturadas());
    }

    @Test
    void elContratoNotaYLaNotaRealCompartenConsultarConUsuario() throws Exception {
        Method consultaNota = Nota.class.getMethod("consultar", Usuario.class);
        Method consultaReal = NotaReal.class.getMethod("consultar", Usuario.class);
        Method consultaProxy = NotaProxy.class.getMethod("consultar", Usuario.class);

        assertEquals(void.class, consultaNota.getReturnType());
        assertEquals(1, consultaNota.getParameterCount());
        assertEquals(void.class, consultaReal.getReturnType());
        assertEquals(void.class, consultaProxy.getReturnType());
        assertTrue(Nota.class.isAssignableFrom(NotaReal.class));
        assertTrue(Nota.class.isAssignableFrom(NotaProxy.class));
    }

    @Test
    void elProxyEnvuelveLaNotaRealYSoloDelegaCuandoAutoriza() throws Exception {
        Alumno ana = crearAlumno("Ana");
        Alumno carlos = crearAlumno("Carlos");
        Constructor<NotaProxy> constructor = NotaProxy.class.getConstructor(Alumno.class, double.class);
        boolean envuelveNotaReal = Arrays.stream(NotaProxy.class.getDeclaredFields())
                .anyMatch(campo -> campo.getType() == NotaReal.class);
        Nota notaProxy = constructor.newInstance(ana, NOTA_ANA);

        notaProxy.consultar(carlos);

        List<String> lineasDenegadas = lineasCapturadas();
        assertEquals(List.of("Acceso denegado"), lineasDenegadas);
        assertFalse(lineasDenegadas.contains("Nota de Ana: 8.5"));

        limpiarSalida();

        notaProxy.consultar(ana);

        assertEquals(List.of("Nota de Ana: 8.5"), lineasCapturadas());
        assertTrue(envuelveNotaReal);
    }

    private Alumno crearAlumno(String nombre) {
        return (Alumno) UsuarioFactory.crearUsuario("alumno", nombre);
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
