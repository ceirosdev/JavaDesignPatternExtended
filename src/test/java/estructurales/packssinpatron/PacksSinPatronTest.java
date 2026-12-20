package estructurales.packssinpatron;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PacksSinPatronTest {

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
    void mainMuestraElPackOficinaConSusArticulosYPrecioTotal() {
        new Main().main();

        String esperada =
                "Pack: Pack Oficina\n"
                        + "Ratón -> 20.0 €\n"
                        + "Teclado -> 30.0 €\n"
                        + "Monitor -> 150.0 €\n"
                        + "Total: 200.0 €\n";
        assertEquals(esperada, salidaCapturada());
    }

    @Test
    void elPackCalculaElPrecioTotalDeSusArticulos() {
        PackProductos pack = new PackProductos("Pack Oficina");
        pack.agregarArticulo(new Articulo("Ratón", 20.0));
        pack.agregarArticulo(new Articulo("Teclado", 30.0));
        pack.agregarArticulo(new Articulo("Monitor", 150.0));

        assertEquals(200.0, pack.calcularPrecio());
    }

    @Test
    void elPackSoloAdmiteArticulosYNoComparteInterfazConArticulo() throws NoSuchMethodException {
        assertTrue(tieneMetodoPublico(PackProductos.class, "agregarArticulo", Articulo.class));
        assertFalse(aceptaOtroPackEnSuApiPublica());
        assertEquals(0, Articulo.class.getInterfaces().length);

        Set<Class<?>> interfacesComunes = interfacesDe(Articulo.class);
        interfacesComunes.retainAll(interfacesDe(PackProductos.class));
        assertTrue(interfacesComunes.isEmpty());
    }

    private boolean tieneMetodoPublico(Class<?> tipo, String nombre, Class<?>... parametros)
            throws NoSuchMethodException {
        tipo.getMethod(nombre, parametros);
        return true;
    }

    private boolean aceptaOtroPackEnSuApiPublica() {
        for (Method metodo : PackProductos.class.getMethods()) {
            if (metodo.getDeclaringClass() == Object.class) {
                continue;
            }
            for (Class<?> parametro : metodo.getParameterTypes()) {
                if (parametro.isAssignableFrom(PackProductos.class)) {
                    return true;
                }
            }
        }
        return false;
    }

    private Set<Class<?>> interfacesDe(Class<?> tipo) {
        Set<Class<?>> interfaces = new HashSet<>();
        for (Class<?> actual = tipo; actual != null; actual = actual.getSuperclass()) {
            for (Class<?> interfaz : actual.getInterfaces()) {
                anadirInterfaces(interfaz, interfaces);
            }
        }
        return interfaces;
    }

    private void anadirInterfaces(Class<?> interfaz, Set<Class<?>> interfaces) {
        if (!interfaces.add(interfaz)) {
            return;
        }
        for (Class<?> heredada : interfaz.getInterfaces()) {
            anadirInterfaces(heredada, interfaces);
        }
    }

    private String salidaCapturada() {
        captura.flush();
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
