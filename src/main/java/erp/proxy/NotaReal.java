package erp.proxy;

import static java.lang.IO.println;

import erp.usuarios.Alumno;
import erp.usuarios.Usuario;
import java.util.Locale;

// Nota real de una alumna o alumno: imprime la nota formateada con un decimal.
public class NotaReal implements Nota {

    private final Alumno propietario;
    private final double nota;

    public NotaReal(Alumno propietario, double nota) {
        this.propietario = propietario;
        this.nota = nota;
    }

    @Override
    public void consultar(Usuario usuario) {
        println("Nota de " + propietario.getNombre() + ": "
                + String.format(Locale.ROOT, "%.1f", nota));
    }
}
