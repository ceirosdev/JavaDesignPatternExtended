package erp.state;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import erp.builder.CursoBuilder;
import erp.cursos.Curso;
import erp.factory.UsuarioFactory;
import erp.matriculas.Matricula;
import erp.observer.AuditoriaObserver;
import erp.observer.DashboardObserver;
import erp.observer.EmailObserver;
import erp.usuarios.Alumno;
import erp.usuarios.Profesor;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EstadoMatriculaTest {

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
    void matriculaNuevaEmpiezaEnEstadoPendienteSinImprimirNada() {
        Matricula matricula = new Matricula(crearAlumno("Ana"), crearCurso());

        String estado = matricula.getEstado();

        assertEquals("Pendiente", estado);
        assertEquals("", salidaCapturada());
    }

    @Test
    void transicionesValidasActualizanElEstadoEImprimenCadaNuevoEstado() {
        Matricula matricula = new Matricula(crearAlumno("Ana"), crearCurso());

        matricula.pagar();
        String estadoTrasPagar = matricula.getEstado();
        assertEquals("Pagada", estadoTrasPagar);
        assertEquals("Estado de la matrícula: Pagada\n", salidaCapturada());

        limpiarSalida();
        matricula.activar();
        String estadoTrasActivar = matricula.getEstado();
        assertEquals("Activa", estadoTrasActivar);
        assertEquals("Estado de la matrícula: Activa\n", salidaCapturada());

        limpiarSalida();
        matricula.finalizar();
        String estadoTrasFinalizar = matricula.getEstado();
        assertEquals("Finalizada", estadoTrasFinalizar);
        assertEquals("Estado de la matrícula: Finalizada\n", salidaCapturada());
    }

    @Test
    void transicionesInvalidasDesdePendienteLanzanExcepcionSinCambiarEstadoNiNotificar() {
        Matricula matricula = new Matricula(crearAlumno("Ana"), crearCursoConObservadores());

        IllegalStateException alActivar = assertThrows(IllegalStateException.class, matricula::activar);
        assertEquals("Solo se puede activar una matrícula pagada.", alActivar.getMessage());
        assertEquals("Pendiente", matricula.getEstado());
        assertEquals("", salidaCapturada());

        IllegalStateException alFinalizar = assertThrows(IllegalStateException.class, matricula::finalizar);
        assertEquals("Solo se puede finalizar una matrícula activa.", alFinalizar.getMessage());
        assertEquals("Pendiente", matricula.getEstado());
        assertEquals("", salidaCapturada());
    }

    @Test
    void transicionesInvalidasDesdePagadaLanzanExcepcionSinCambiarEstadoNiNotificar() {
        Matricula matricula = new Matricula(crearAlumno("Ana"), crearCursoConObservadores());
        matricula.pagar();
        limpiarSalida();

        IllegalStateException alPagar = assertThrows(IllegalStateException.class, matricula::pagar);
        assertEquals("Solo se puede pagar una matrícula pendiente.", alPagar.getMessage());
        assertEquals("Pagada", matricula.getEstado());
        assertEquals("", salidaCapturada());

        IllegalStateException alFinalizar = assertThrows(IllegalStateException.class, matricula::finalizar);
        assertEquals("Solo se puede finalizar una matrícula activa.", alFinalizar.getMessage());
        assertEquals("Pagada", matricula.getEstado());
        assertEquals("", salidaCapturada());
    }

    @Test
    void transicionesInvalidasDesdeActivaLanzanExcepcionSinCambiarEstadoNiNotificar() {
        Matricula matricula = new Matricula(crearAlumno("Ana"), crearCursoConObservadores());
        matricula.pagar();
        matricula.activar();
        limpiarSalida();

        IllegalStateException alPagar = assertThrows(IllegalStateException.class, matricula::pagar);
        assertEquals("Solo se puede pagar una matrícula pendiente.", alPagar.getMessage());
        assertEquals("Activa", matricula.getEstado());
        assertEquals("", salidaCapturada());

        IllegalStateException alActivar = assertThrows(IllegalStateException.class, matricula::activar);
        assertEquals("Solo se puede activar una matrícula pagada.", alActivar.getMessage());
        assertEquals("Activa", matricula.getEstado());
        assertEquals("", salidaCapturada());
    }

    @Test
    void transicionesInvalidasDesdeFinalizadaLanzanExcepcionSinCambiarEstadoNiNotificar() {
        Matricula matricula = new Matricula(crearAlumno("Ana"), crearCursoConObservadores());
        matricula.pagar();
        matricula.activar();
        matricula.finalizar();
        limpiarSalida();

        IllegalStateException alPagar = assertThrows(IllegalStateException.class, matricula::pagar);
        assertEquals("Solo se puede pagar una matrícula pendiente.", alPagar.getMessage());
        assertEquals("Finalizada", matricula.getEstado());
        assertEquals("", salidaCapturada());

        IllegalStateException alActivar = assertThrows(IllegalStateException.class, matricula::activar);
        assertEquals("Solo se puede activar una matrícula pagada.", alActivar.getMessage());
        assertEquals("Finalizada", matricula.getEstado());
        assertEquals("", salidaCapturada());

        IllegalStateException alFinalizar = assertThrows(IllegalStateException.class, matricula::finalizar);
        assertEquals("Solo se puede finalizar una matrícula activa.", alFinalizar.getMessage());
        assertEquals("Finalizada", matricula.getEstado());
        assertEquals("", salidaCapturada());
    }

    @Test
    void finalizarDesdeActivaImprimeElEstadoAntesDeNotificarALosObservadores() {
        Matricula matricula = new Matricula(crearAlumno("Ana"), crearCursoConObservadores());
        matricula.pagar();
        matricula.activar();
        limpiarSalida();

        matricula.finalizar();

        assertEquals("Finalizada", matricula.getEstado());
        assertEquals("Estado de la matrícula: Finalizada\n"
                + "Email enviado\n"
                + "Auditoría registrada\n"
                + "Dashboard actualizado\n", salidaCapturada());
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

    private Curso crearCursoConObservadores() {
        Curso curso = crearCurso();
        curso.agregarObservador(new EmailObserver());
        curso.agregarObservador(new AuditoriaObserver());
        curso.agregarObservador(new DashboardObserver());
        return curso;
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
