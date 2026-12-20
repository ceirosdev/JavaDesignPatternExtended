package erp.decorator;

import static java.lang.IO.println;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import erp.builder.CursoBuilder;
import erp.certificados.Certificado;
import erp.certificados.CertificadoBasico;
import erp.cursos.Curso;
import erp.factory.UsuarioFactory;
import erp.usuarios.Alumno;
import erp.usuarios.Profesor;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CertificadoDecoratorTest {

    private static final Profesor LUIS = (Profesor) UsuarioFactory.crearUsuario("profesor", "Luis");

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
    void certificadoBasicoMuestraSoloLaLineaDelCertificado() {
        Alumno ana = crearAlumno("Ana");
        Curso curso = crearCurso();

        new CertificadoBasico(ana, curso).mostrar();

        assertEquals(List.of("Certificado de Ana: Programación Java"), lineasCapturadas());
    }

    @Test
    void firmaDigitalYCodigoQrSeAnadenTrasElCertificadoEnElOrdenDeEnvoltorio() {
        Alumno ana = crearAlumno("Ana");
        Curso curso = crearCurso();
        Certificado certificado = new CodigoQRDecorator(
                new FirmaDigitalDecorator(new CertificadoBasico(ana, curso)));

        certificado.mostrar();

        assertEquals(List.of(
                "Certificado de Ana: Programación Java",
                "Firma digital",
                "Código QR"), lineasCapturadas());
    }

    @Test
    void logoSeAnadeTrasElCertificado() {
        Alumno ana = crearAlumno("Ana");
        Curso curso = crearCurso();
        Certificado certificado = new LogoDecorator(new CertificadoBasico(ana, curso));

        certificado.mostrar();

        assertEquals(List.of(
                "Certificado de Ana: Programación Java",
                "Logo de la academia"), lineasCapturadas());
    }

    @Test
    void elContratoCertificadoDeclaraMostrar() throws Exception {
        Method mostrar = Certificado.class.getMethod("mostrar");

        assertEquals(0, mostrar.getParameterCount());
        assertEquals(void.class, mostrar.getReturnType());
        assertTrue(Certificado.class.isAssignableFrom(CertificadoBasico.class));
    }

    @Test
    void losTresDecoradoresImplementanCertificadoYEnvuelvenOtroCertificado() throws Exception {
        for (Class<? extends Certificado> tipo : List.of(
                FirmaDigitalDecorator.class,
                CodigoQRDecorator.class,
                LogoDecorator.class)) {
            assertTrue(Certificado.class.isAssignableFrom(tipo));
            Constructor<?> constructor = tipo.getConstructor(Certificado.class);
            assertEquals(1, constructor.getParameterCount());
            assertEquals(Certificado.class, constructor.getParameterTypes()[0]);
            assertTrue(tieneCampoCertificado(tipo));
        }
    }

    @Test
    void cadaDecoradorMuestraPrimeroElCertificadoEnvueltoYDespuesSuLinea() {
        Certificado contenido = () -> println("Certificado de prueba");
        List<Certificado> decoradores = List.of(
                new FirmaDigitalDecorator(contenido),
                new CodigoQRDecorator(contenido),
                new LogoDecorator(contenido));
        List<String> lineasEsperadas = List.of(
                "Certificado de prueba",
                "Firma digital");
        List<String> lineasEsperadasQr = List.of(
                "Certificado de prueba",
                "Código QR");
        List<String> lineasEsperadasLogo = List.of(
                "Certificado de prueba",
                "Logo de la academia");

        decoradores.get(0).mostrar();
        assertEquals(lineasEsperadas, lineasCapturadas());
        limpiarSalida();
        decoradores.get(1).mostrar();
        assertEquals(lineasEsperadasQr, lineasCapturadas());
        limpiarSalida();
        decoradores.get(2).mostrar();
        assertEquals(lineasEsperadasLogo, lineasCapturadas());
    }

    private boolean tieneCampoCertificado(Class<?> tipo) {
        Class<?> actual = tipo;
        while (actual != null && actual != Object.class) {
            for (Field campo : actual.getDeclaredFields()) {
                if (campo.getType() == Certificado.class) {
                    return true;
                }
            }
            actual = actual.getSuperclass();
        }
        return false;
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
