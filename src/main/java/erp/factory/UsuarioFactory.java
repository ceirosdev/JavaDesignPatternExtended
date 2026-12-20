package erp.factory;

import erp.usuarios.Administrador;
import erp.usuarios.Alumno;
import erp.usuarios.Profesor;
import erp.usuarios.Usuario;

// Fábrica que centraliza la creación de los distintos tipos de usuario del ERP.
public class UsuarioFactory {

    private static final String ROL_ALUMNO = "alumno";
    private static final String ROL_PROFESOR = "profesor";
    private static final String ROL_ADMINISTRADOR = "administrador";

    public static Usuario crearUsuario(String rol, String nombre) {
        if (!esRolValido(rol)) {
            throw new IllegalArgumentException("El rol debe ser «alumno», «profesor» o «administrador».");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        if (ROL_ALUMNO.equals(rol)) {
            return new Alumno(nombre);
        }
        if (ROL_PROFESOR.equals(rol)) {
            return new Profesor(nombre);
        }
        return new Administrador(nombre);
    }

    private static boolean esRolValido(String rol) {
        return ROL_ALUMNO.equals(rol) || ROL_PROFESOR.equals(rol) || ROL_ADMINISTRADOR.equals(rol);
    }
}
