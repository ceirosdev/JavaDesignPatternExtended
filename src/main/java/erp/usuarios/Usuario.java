package erp.usuarios;

// Contrato común de los usuarios del ERP: nombre, rol y representación textual.
public abstract class Usuario {

    private final String nombre;

    protected Usuario(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract String getRol();

    @Override
    public String toString() {
        return getRol() + " " + nombre;
    }
}
