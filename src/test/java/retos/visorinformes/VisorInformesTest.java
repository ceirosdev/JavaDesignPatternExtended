package retos.visorinformes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class VisorInformesTest {

    @Test
    void mainMuestraLaCargaUnicaDeVentasYLasMarcasEnElOrdenEsperado() {
        String salida = capturarSalida(() -> new Main().main());
        String esperada = String.join("\n", List.of(
                "Cargando informe: Ventas",
                "ENCABEZADO: Ventas",
                "Contenido del informe: Ventas",
                "CONFIDENCIAL",
                "ENCABEZADO: Ventas",
                "Contenido del informe: Ventas",
                "CONFIDENCIAL",
                "ENCABEZADO: Ventas",
                "Contenido del informe: Ventas",
                "Contenido del informe: Ventas",
                "CONFIDENCIAL",
                "Contenido del informe: Ventas")) + "\n";

        assertEquals(esperada, salida);
        assertEquals(1, salida.lines().filter("Cargando informe: Ventas"::equals).count());
        assertTrue(salida.lines().noneMatch(linea -> linea.contains("Compras")));
    }

    @Test
    void lasConsultasDeVentasCompartenLaCargaYAplicanLasMarcasPorSeparadoOJuntas() {
        Informe ventas = new ProxyInforme("Ventas");
        Informe compras = new ProxyInforme("Compras");
        Informe ventasConAmbasMarcas = new DecoradorConfidencialidad(
                new DecoradorEncabezado(ventas));
        Informe ventasConEncabezado = new DecoradorEncabezado(ventas);
        Informe ventasConConfidencialidad = new DecoradorConfidencialidad(ventas);
        List<String> contenidos = new ArrayList<>();

        String salida = capturarSalida(() -> {
            contenidos.add(ventasConAmbasMarcas.obtenerContenido());
            contenidos.add(ventasConAmbasMarcas.obtenerContenido());
            contenidos.add(ventasConEncabezado.obtenerContenido());
            contenidos.add(ventasConConfidencialidad.obtenerContenido());
            contenidos.add(ventas.obtenerContenido());
            assertEquals("Compras", compras.getNombre());
        });

        assertEquals("Cargando informe: Ventas\n", salida);
        assertEquals(List.of(
                String.join("\n", List.of(
                        "ENCABEZADO: Ventas",
                        "Contenido del informe: Ventas",
                        "CONFIDENCIAL")),
                String.join("\n", List.of(
                        "ENCABEZADO: Ventas",
                        "Contenido del informe: Ventas",
                        "CONFIDENCIAL")),
                String.join("\n", List.of(
                        "ENCABEZADO: Ventas",
                        "Contenido del informe: Ventas")),
                String.join("\n", List.of(
                        "Contenido del informe: Ventas",
                        "CONFIDENCIAL")),
                "Contenido del informe: Ventas"), contenidos);
        assertFalse(salida.contains("Compras"));
        assertEquals(1, salida.lines().filter("Cargando informe: Ventas"::equals).count());
    }

    @Test
    void unInformeNuncaConsultadoNoSeCargaNiImprimeNingunaLinea() {
        Informe compras = new ProxyInforme("Compras");
        String salida = capturarSalida(() -> assertEquals("Compras", compras.getNombre()));

        assertEquals("", salida);
    }

    private String capturarSalida(Runnable accion) {
        PrintStream salidaOriginal = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream captura = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            try {
                System.setOut(captura);
                accion.run();
            } finally {
                System.setOut(salidaOriginal);
            }
            captura.flush();
        }
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
