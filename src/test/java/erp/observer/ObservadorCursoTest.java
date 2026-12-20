package erp.observer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import erp.builder.CursoBuilder;
import erp.cursos.Curso;
import erp.factory.UsuarioFactory;
import erp.usuarios.Profesor;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ObservadorCursoTest {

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
    void notificaALosObservadoresEnOrdenDeRegistro() {
        Curso curso = crearCurso();
        EmailObserver email = new EmailObserver();
        AuditoriaObserver auditoria = new AuditoriaObserver();
        DashboardObserver dashboard = new DashboardObserver();

        curso.agregarObservador(email);
        curso.agregarObservador(auditoria);
        curso.agregarObservador(dashboard);
        curso.finalizar();

        assertEquals("Email enviado\nAuditoría registrada\nDashboard actualizado\n", salidaCapturada());
    }

    @Test
    void retirarUnObservadorEvitaSuMensaje() {
        Curso curso = crearCurso();
        EmailObserver email = new EmailObserver();
        AuditoriaObserver auditoria = new AuditoriaObserver();
        DashboardObserver dashboard = new DashboardObserver();

        curso.agregarObservador(email);
        curso.agregarObservador(auditoria);
        curso.agregarObservador(dashboard);
        curso.retirarObservador(auditoria);
        curso.finalizar();

        assertEquals("Email enviado\nDashboard actualizado\n", salidaCapturada());
    }

    @Test
    void sinObservadoresNoImprimeNingunaLinea() {
        Curso curso = crearCurso();

        curso.finalizar();

        assertEquals("", salidaCapturada());
    }

    @Test
    void losTresObservadoresImplementanElContratoComun() {
        assertTrue(ObservadorCurso.class.isAssignableFrom(EmailObserver.class));
        assertTrue(ObservadorCurso.class.isAssignableFrom(AuditoriaObserver.class));
        assertTrue(ObservadorCurso.class.isAssignableFrom(DashboardObserver.class));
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

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
