package comportamiento.observable3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SuscriptoresCanalYoutubeTest {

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
    void mainMuestraLaSubidaYNotificaASusSuscriptores() {
        new Main().main();

        String esperada = "Nuevo vídeo subido: Patrón Observer explicado\n"
                + "Ana ha recibido el aviso del nuevo vídeo: Patrón Observer explicado\n"
                + "Luis ha recibido el aviso del nuevo vídeo: Patrón Observer explicado\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void suscriptorDeclaraActualizarYUsuarioLoImplementa() throws NoSuchMethodException {
        Method metodo = Suscriptor.class.getMethod("actualizar", String.class);

        assertEquals(void.class, metodo.getReturnType());
        assertTrue(Suscriptor.class.isInterface());
        assertTrue(Suscriptor.class.isAssignableFrom(Usuario.class));
    }

    @Test
    void canalYoutubeExponeAgregarSuscriptorYSubirVideo() throws NoSuchMethodException {
        Method agregar = CanalYoutube.class.getMethod("agregarSuscriptor", Suscriptor.class);
        Method subir = CanalYoutube.class.getMethod("subirVideo", String.class);

        assertEquals(void.class, agregar.getReturnType());
        assertEquals(void.class, subir.getReturnType());
    }

    @Test
    void canalYoutubeAnunciaLaSubidaYNotificaEnOrdenDeRegistro() {
        CanalYoutube canal = new CanalYoutube();
        Usuario ana = new Usuario("Ana");
        Usuario luis = new Usuario("Luis");

        canal.agregarSuscriptor(ana);
        canal.agregarSuscriptor(luis);
        canal.subirVideo("Patrón Observer explicado");

        String esperada = "Nuevo vídeo subido: Patrón Observer explicado\n"
                + "Ana ha recibido el aviso del nuevo vídeo: Patrón Observer explicado\n"
                + "Luis ha recibido el aviso del nuevo vídeo: Patrón Observer explicado\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void canalYoutubeNotificaElTituloRespetandoElOrdenDeRegistro() {
        CanalYoutube canal = new CanalYoutube();
        List<String> avisos = new ArrayList<>();
        Suscriptor primero = titulo -> avisos.add("primero: " + titulo);
        Suscriptor segundo = titulo -> avisos.add("segundo: " + titulo);

        canal.agregarSuscriptor(primero);
        canal.agregarSuscriptor(segundo);
        canal.subirVideo("Patrón Observer explicado");

        assertEquals(
                List.of(
                        "primero: Patrón Observer explicado",
                        "segundo: Patrón Observer explicado"),
                avisos);
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
