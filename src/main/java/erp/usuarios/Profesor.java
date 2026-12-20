package erp.usuarios;

public class Profesor extends Usuario {

    public Profesor(String nombre) {
        super(nombre);
    }

    @Override
    public String getRol() {
        return "Profesor";
    }
}
