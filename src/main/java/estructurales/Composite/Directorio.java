package estructurales.Composite;

import static java.lang.IO.println;

import java.util.ArrayList;

// Guía. Relación con Componente. En el diagrama, «implementa y contiene hijos».
public class Directorio implements Componente {
    private String nombre;
    private ArrayList<Componente> componentes = new ArrayList<>();

    public Directorio(String nombre) {
        this.nombre = nombre;
    }

    public void agregar(Componente componente) {
        componentes.add(componente);
    }

    @Override
    public void mostrar() { // Sobrescribimos el método mostrar
        println("Directorio: " + nombre);
        for (Componente componente : componentes) {
            componente.mostrar();
        }
    }
}
