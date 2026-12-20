package retos.transportepedidos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;

class TransportePedidosTest {

    @Test
    void mainMuestraLasLiquidacionesDelPedidoYElRechazoDePesoCero() {
        PrintStream salidaOriginal = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream captura = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            try {
                System.setOut(captura);
                new Main().main();
            } finally {
                System.setOut(salidaOriginal);
            }
            captura.flush();
        }
        String salida = buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
        String esperada = String.join("\n", List.of(
                "2 kg, envío normal: 400 céntimos",
                "2 kg, envío rápido: 760 céntimos",
                "El peso debe ser al menos 1 kg.")) + "\n";

        assertEquals(esperada, salida);
    }

    @Test
    void elPedidoDeDosKilosCambiaDeModalidadConservandoPesoEIdentidad() {
        Pedido pedido = new Pedido(2, new EnvioNormal());
        Pedido mismaReferencia = pedido;
        assertEquals(400, pedido.liquidar());
        assertEquals(2, pedido.getPeso());

        pedido.cambiarModalidad(new EnvioRapido());

        assertSame(mismaReferencia, pedido);
        assertEquals(2, pedido.getPeso());
        assertEquals(760, pedido.liquidar());
    }

    @Test
    void elPedidoDeUnKiloSeLiquidaConAmbasModalidades() {
        Pedido pedido = new Pedido(1, new EnvioNormal());
        assertEquals(1, pedido.getPeso());
        assertEquals(350, pedido.liquidar());

        pedido.cambiarModalidad(new EnvioRapido());
        assertEquals(1, pedido.getPeso());
        assertEquals(680, pedido.liquidar());
    }

    @Test
    void crearUnPedidoConPesoMenorQueUnoLanzaExcepcion() {
        IllegalArgumentException errorCero = assertThrows(IllegalArgumentException.class,
                () -> new Pedido(0, new EnvioNormal()));
        assertEquals("El peso debe ser al menos 1 kg.", errorCero.getMessage());

        IllegalArgumentException errorNegativo = assertThrows(IllegalArgumentException.class,
                () -> new Pedido(-1, new EnvioRapido()));
        assertEquals("El peso debe ser al menos 1 kg.", errorNegativo.getMessage());
    }
}
