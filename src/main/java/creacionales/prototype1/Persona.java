package creacionales.prototype1;

// Clase Persona
// Guía. Relación con Cloneable. En el diagrama, «implementa».
class Persona implements Cloneable {
    private String nombre;

    public Persona(String nombre) {
        this.nombre = nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    // Sobrescribir el método clone() que declara la interfaz Cloneable
    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
