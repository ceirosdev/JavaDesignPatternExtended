package estructurales.AdapterBásico;

import static java.lang.IO.println;

public class Main {

    // Guía. Predecir qué métodos son visibles según el tipo declarado.
    void main() {
        Circulo circulo = new Circulo(3);
        Forma circuloAdaptado = new CirculoAdapter(circulo);
        CirculoAdapter circuloAdaptado2 = new CirculoAdapter(circulo);

        // Con la referencia Forma solo se puede invocar obtenerArea().
        println("Área del círculo invocando a circuloAdaptado: " + circuloAdaptado.obtenerArea());
        // Con la referencia CirculoAdapter se puede invocar también mensaje().
        println("Área del círculo invocando a circuloAdaptado2: " + circuloAdaptado2.obtenerArea());
        println("Informe: " + circuloAdaptado2.mensaje());
    }
}
