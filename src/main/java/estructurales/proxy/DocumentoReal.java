package estructurales.proxy;

import static java.lang.IO.println;

// Guía. Relación con Documento. En el diagrama, «implementan».
public class DocumentoReal implements Documento {
    private String nombre;

    public DocumentoReal(String nombre) {
        this.nombre = nombre;
        cargarDesdeDisco(nombre);
    }

    private void cargarDesdeDisco(String nombre) {
        println("Cargando " + nombre + ".");
    }

    @Override
    public void mostrar() {
        println("Mostrando " + nombre + ".");
    }
}
