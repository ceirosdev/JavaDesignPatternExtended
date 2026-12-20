package erp.usuarios;

public class Alumno extends Usuario {

    public Alumno(String nombre) {
        super(nombre);
    }

    @Override
    public String getRol() {
        return "Alumno";
    }
}
