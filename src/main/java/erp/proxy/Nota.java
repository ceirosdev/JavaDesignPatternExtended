package erp.proxy;

import erp.usuarios.Usuario;

// Contrato común de las notas del ERP: consulta controlada según el usuario.
public interface Nota {

    void consultar(Usuario usuario);
}
