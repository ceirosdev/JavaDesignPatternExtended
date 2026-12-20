package erp.usuarios;

public class Administrador extends Usuario {

    public Administrador(String nombre) {
        super(nombre);
    }

    @Override
    public String getRol() {
        return "Administrador";
    }
}
