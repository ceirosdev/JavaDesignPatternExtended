package retos.presupuestocapitulos;

import static java.lang.IO.println;

public class Main {

    // Patrón Composite: representa partidas y capítulos como un árbol uniforme donde
    // una partida individual y un capítulo completo se suman de la misma forma y a
    // cualquier profundidad, incluido el capítulo vacío.
    void main() {
        Partida material = new Partida("Material", 120);
        Partida montaje = new Partida("Montaje", 80);
        Capitulo subcapitulo = new Capitulo("Subcapítulo");
        subcapitulo.agregar(new Partida("Partida", 50));
        subcapitulo.agregar(new Partida("Partida", 30));

        Capitulo principal = new Capitulo("Capítulo principal");
        principal.agregar(material);
        principal.agregar(montaje);
        principal.agregar(subcapitulo);

        imprimirElemento(principal, "");
        println("Total capítulo principal: " + principal.coste() + " €");
        println("Total partida Material: " + material.coste() + " €");

        Capitulo vacio = new Capitulo("Capítulo vacío");
        println("Total capítulo vacío: " + vacio.coste() + " €");
    }

    private void imprimirElemento(ElementoPresupuesto elemento, String sangria) {
        if (elemento instanceof Capitulo capitulo) {
            println(sangria + capitulo.getNombre());
            for (ElementoPresupuesto hijo : capitulo.getElementos()) {
                imprimirElemento(hijo, sangria + "  ");
            }
        } else if (elemento instanceof Partida partida) {
            println(sangria + partida.getNombre() + ": " + partida.coste() + " €");
        }
    }
}
