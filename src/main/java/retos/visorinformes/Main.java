package retos.visorinformes;

import static java.lang.IO.println;

public class Main {

    // Patrón Proxy (carga diferida/caché) + Decorator (marcas opcionales): el
    // proxy difiere la carga costosa del informe hasta la primera consulta y
    // reutiliza el resultado en las consultas siguientes del mismo informe; un
    // informe nunca consultado no se carga ni imprime nada, y los decoradores
    // añaden encabezado y aviso de confidencialidad por separado o juntos sin
    // repetir la carga.
    // Esquema de clases: Main ──usa──> Informe (interfaz; componente común);
    // InformeReal (informe real), ProxyInforme (proxy de carga diferida/caché)
    // y DecoradorInforme (decorador base abstracto) ──implementa──> Informe;
    // ProxyInforme ──crea/contiene──> InformeReal; DecoradorInforme
    // ──envuelve──> Informe; DecoradorEncabezado (decorador de encabezado) y
    // DecoradorConfidencialidad (decorador de confidencialidad)
    // ──extiende──> DecoradorInforme.
    void main() {
        Informe ventas = new ProxyInforme("Ventas");
        Informe compras = new ProxyInforme("Compras");

        Informe ventasConAmbasMarcas = new DecoradorConfidencialidad(
                new DecoradorEncabezado(ventas));
        println(ventasConAmbasMarcas.obtenerContenido());
        println(ventasConAmbasMarcas.obtenerContenido());

        println(new DecoradorEncabezado(ventas).obtenerContenido());
        println(new DecoradorConfidencialidad(ventas).obtenerContenido());
        println(ventas.obtenerContenido());
    }
}
