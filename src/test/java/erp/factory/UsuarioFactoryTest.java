package erp.factory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import erp.usuarios.Administrador;
import erp.usuarios.Alumno;
import erp.usuarios.Profesor;
import erp.usuarios.Usuario;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class UsuarioFactoryTest {

    @Test
    void creaAlumnoProfesorYAdministradorConSusNombresYRepresentaciones() {
        Usuario ana = UsuarioFactory.crearUsuario("alumno", "Ana");
        Usuario luis = UsuarioFactory.crearUsuario("profesor", "Luis");
        Usuario marta = UsuarioFactory.crearUsuario("administrador", "Marta");

        assertInstanceOf(Alumno.class, ana);
        assertEquals("Ana", ana.getNombre());
        assertEquals("Alumno", ana.getRol());
        assertEquals("Alumno Ana", ana.toString());

        assertInstanceOf(Profesor.class, luis);
        assertEquals("Luis", luis.getNombre());
        assertEquals("Profesor", luis.getRol());
        assertEquals("Profesor Luis", luis.toString());

        assertInstanceOf(Administrador.class, marta);
        assertEquals("Marta", marta.getNombre());
        assertEquals("Administrador", marta.getRol());
        assertEquals("Administrador Marta", marta.toString());
    }

    @Test
    void rechazaRolesDesconocidosVaciosOSoloConEspacios() {
        List<String> rolesInvalidos = Arrays.asList("intruso", "Alumno", "", "  ", null);

        for (String rol : rolesInvalidos) {
            IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                    () -> UsuarioFactory.crearUsuario(rol, "Ana"));
            assertEquals("El rol debe ser «alumno», «profesor» o «administrador».", excepcion.getMessage());
        }
    }

    @Test
    void rechazaNombresNulosVaciosOSoloConEspacios() {
        List<String> nombresInvalidos = Arrays.asList(null, "", "   ");

        for (String rol : List.of("alumno", "profesor", "administrador")) {
            for (String nombre : nombresInvalidos) {
                IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                        () -> UsuarioFactory.crearUsuario(rol, nombre));
                assertEquals("El nombre no puede estar vacío.", excepcion.getMessage());
            }
        }
    }
}
