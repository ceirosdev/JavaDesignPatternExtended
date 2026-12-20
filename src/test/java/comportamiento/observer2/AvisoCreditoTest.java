package comportamiento.observer2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AvisoCreditoTest {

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
    void mainAvisaSiElImporteSuperaElLimiteDeCredito() {
        new Main().main();

        String esperada = "¡Alerta! Ha excedido el límite de crédito 3000.0 euros.\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void usuarioNoAvisaSiElImporteNoSuperaElLimite() {
        Credito credito = new Credito();
        Usuario usuario = new Usuario(3000);

        credito.agregarObservador(usuario);
        credito.setimporteActual(1000);

        assertEquals("", salidaCapturada());
    }

    @Test
    void eliminarObservadorDetieneLasNotificaciones() {
        Credito credito = new Credito();
        Usuario usuario = new Usuario(3000);

        credito.agregarObservador(usuario);
        credito.eliminarObservador(usuario);
        credito.setimporteActual(5000);

        assertEquals("", salidaCapturada());
    }

    @Test
    void observerDeclaraExtraerYUsuarioLoImplementa() throws NoSuchMethodException {
        Method metodo = Observer.class.getMethod("extraer", double.class);

        assertEquals(void.class, metodo.getReturnType());
        assertTrue(Observer.class.isInterface());
        assertTrue(Observer.class.isAssignableFrom(Usuario.class));
    }

    @Test
    void creditoExponeAgregarYEliminarObservador() throws NoSuchMethodException {
        Method agregar = Credito.class.getMethod("agregarObservador", Observer.class);
        Method eliminar = Credito.class.getMethod("eliminarObservador", Observer.class);

        assertEquals(void.class, agregar.getReturnType());
        assertEquals(void.class, eliminar.getReturnType());
    }

    @Test
    void creditoNotificaElImporteActualMedianteExtraer() {
        Credito credito = new Credito();
        double[] importeRecibido = {Double.NaN};
        Observer observador = importe -> importeRecibido[0] = importe;

        credito.agregarObservador(observador);
        credito.setimporteActual(2500);

        assertEquals(2500.0, importeRecibido[0]);
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
