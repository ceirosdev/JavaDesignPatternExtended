package erp.proxy;

import static java.lang.IO.println;

import erp.usuarios.Administrador;
import erp.usuarios.Alumno;
import erp.usuarios.Profesor;
import erp.usuarios.Usuario;

// Patrón Proxy: controla el acceso a la nota real según los permisos del usuario.
public class NotaProxy implements Nota {

    private final Alumno propietario;
    private final NotaReal notaReal;

    public NotaProxy(Alumno propietario, double nota) {
        this.propietario = propietario;
        this.notaReal = new NotaReal(propietario, nota);
    }

    @Override
    public void consultar(Usuario usuario) {
        if (usuario != null && (usuario == propietario
                || usuario instanceof Profesor
                || usuario instanceof Administrador)) {
            notaReal.consultar(usuario);
        } else {
            println("Acceso denegado");
        }
    }
}
