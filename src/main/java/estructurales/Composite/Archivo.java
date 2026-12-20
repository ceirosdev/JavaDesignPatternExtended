package estructurales.Composite;

import static java.lang.IO.println;

// Guía. Relación con Componente. En el diagrama, «implementa».
public class Archivo implements Componente {
    private String nombre;

    public Archivo(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void mostrar() { // Sobrescribimos el método mostrar
        println("Archivo: " + nombre);
    }
}
