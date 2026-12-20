package retos.presupuestocapitulos;

import java.util.ArrayList;
import java.util.List;

public class Capitulo implements ElementoPresupuesto {

    private final String nombre;
    private final List<ElementoPresupuesto> elementos = new ArrayList<>();

    public Capitulo(String nombre) {
        this.nombre = nombre;
    }

    public void agregar(ElementoPresupuesto elemento) {
        if (elemento == this || (elemento instanceof Capitulo candidato && candidato.contiene(this))) {
            throw new IllegalArgumentException("Un capítulo no puede ser descendiente de sí mismo.");
        }
        elementos.add(elemento);
    }

    private boolean contiene(ElementoPresupuesto objetivo) {
        for (ElementoPresupuesto elemento : elementos) {
            if (elemento == objetivo) {
                return true;
            }
            if (elemento instanceof Capitulo capitulo && capitulo.contiene(objetivo)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int coste() {
        int total = 0;
        for (ElementoPresupuesto elemento : elementos) {
            total += elemento.coste();
        }
        return total;
    }

    public String getNombre() {
        return nombre;
    }

    public List<ElementoPresupuesto> getElementos() {
        return List.copyOf(elementos);
    }
}
