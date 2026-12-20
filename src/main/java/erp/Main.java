package erp;

import static java.lang.IO.println;

import erp.builder.CursoBuilder;
import erp.certificados.CertificadoBasico;
import erp.command.CerrarCursoCommand;
import erp.command.ExportarPDFCommand;
import erp.command.GenerarInformeCommand;
import erp.cursos.Curso;
import erp.decorator.CodigoQRDecorator;
import erp.decorator.FirmaDigitalDecorator;
import erp.decorator.LogoDecorator;
import erp.facade.MatriculaFacade;
import erp.factory.UsuarioFactory;
import erp.matriculas.Matricula;
import erp.observer.AuditoriaObserver;
import erp.observer.DashboardObserver;
import erp.observer.EmailObserver;
import erp.proxy.NotaProxy;
import erp.strategy.CalculoEvaluacionContinua;
import erp.strategy.CalculoExamenes;
import erp.strategy.CalculoProyectoFinal;
import erp.usuarios.Alumno;
import erp.usuarios.Profesor;
import erp.usuarios.Usuario;
import java.util.Locale;

// Clase de entrada única del ERP académico: demuestra el escenario final y los casos adicionales.
public class Main {

    void main() {
        // Singleton: Logger garantiza una única instancia de registro centralizada para todos los módulos del ERP.
        // Factory Method: UsuarioFactory centraliza la creación de alumnos, profesores y administradores sin construirlos con new desde Main.
        Alumno ana = (Alumno) UsuarioFactory.crearUsuario("alumno", "Ana");
        println("Usuario creado: " + ana);
        Profesor luis = (Profesor) UsuarioFactory.crearUsuario("profesor", "Luis");
        println("Usuario creado: " + luis);
        Usuario marta = UsuarioFactory.crearUsuario("administrador", "Marta");
        println("Usuario creado: " + marta);
        Alumno carlos = (Alumno) UsuarioFactory.crearUsuario("alumno", "Carlos");
        println("Usuario creado: " + carlos);

        // Builder: CursoBuilder construye el curso paso a paso con sus datos y valida los obligatorios y el precio.
        Curso curso = new CursoBuilder()
                .setTitulo("Programación Java")
                .setProfesor(luis)
                .setDuracion(40)
                .setPrecio(120)
                .setDescripcion("Curso de Java 26")
                .build();
        println("Curso creado: " + curso);

        // Observer: los observadores desacoplan la finalización del curso y reaccionan al evento «Curso finalizado» en orden de registro.
        curso.agregarObservador(new EmailObserver());
        curso.agregarObservador(new AuditoriaObserver());
        curso.agregarObservador(new DashboardObserver());

        // Facade: MatriculaFacade encapsula la comprobación de alumno y curso, el registro y el log del alta.
        Matricula matricula = new MatriculaFacade(ana, curso).realizarMatricula();

        // State: los objetos estado controlan las transiciones Pendiente → Pagada → Activa → Finalizada.
        matricula.pagar();
        matricula.activar();
        matricula.finalizar();

        // Decorator: los decoradores añaden firma digital, código QR o logo al certificado básico sin modificarlo.
        new CodigoQRDecorator(new FirmaDigitalDecorator(new CertificadoBasico(ana, curso))).mostrar();

        // Proxy: NotaProxy controla el acceso a la nota según los permisos y deniega con «Acceso denegado».
        NotaProxy notaProxy = new NotaProxy(ana, 8.5);
        notaProxy.consultar(carlos);

        // Command: los comandos administrativos encapsulan acciones como cerrar el curso, generar el informe o exportar el PDF.
        new GenerarInformeCommand().ejecutar();

        // Strategy: las estrategias encapsulan formas intercambiables de calcular la nota final del curso.
        curso.setStrategy(new CalculoExamenes());
        println("Nota final con exámenes: "
                + String.format(Locale.ROOT, "%.1f", curso.calcularNotaFinal(8.0, 9.0, 7.0)));
        curso.setStrategy(new CalculoProyectoFinal());
        println("Nota final con proyecto final: "
                + String.format(Locale.ROOT, "%.1f", curso.calcularNotaFinal(8.0, 9.0, 7.0)));
        curso.setStrategy(new CalculoEvaluacionContinua());
        println("Nota final con evaluación continua: "
                + String.format(Locale.ROOT, "%.1f", curso.calcularNotaFinal(8.0, 9.0, 7.0)));

        new LogoDecorator(new CertificadoBasico(ana, curso)).mostrar();
        new CerrarCursoCommand().ejecutar();
        new ExportarPDFCommand().ejecutar();

        try {
            UsuarioFactory.crearUsuario("intruso", "Nadie");
        } catch (IllegalArgumentException excepcion) {
            println(excepcion.getMessage());
        }

        try {
            new CursoBuilder()
                    .setTitulo("")
                    .setProfesor(luis)
                    .setDuracion(10)
                    .setPrecio(0)
                    .build();
        } catch (IllegalArgumentException excepcion) {
            println(excepcion.getMessage());
        }

        try {
            new CursoBuilder()
                    .setTitulo("Curso de prueba")
                    .setProfesor(luis)
                    .setDuracion(10)
                    .setPrecio(-1)
                    .build();
        } catch (IllegalArgumentException excepcion) {
            println(excepcion.getMessage());
        }

        try {
            new MatriculaFacade(ana, curso).realizarMatricula();
        } catch (IllegalArgumentException excepcion) {
            println(excepcion.getMessage());
        }

        try {
            matricula.pagar();
        } catch (IllegalStateException excepcion) {
            println(excepcion.getMessage());
        }

        try {
            curso.calcularNotaFinal(11.0, 9.0, 7.0);
        } catch (IllegalArgumentException excepcion) {
            println(excepcion.getMessage());
        }
    }
}
