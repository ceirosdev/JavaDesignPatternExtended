package erp.builder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import erp.cursos.Curso;
import erp.factory.UsuarioFactory;
import erp.usuarios.Profesor;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class CursoBuilderTest {

    private static final Profesor LUIS = (Profesor) UsuarioFactory.crearUsuario("profesor", "Luis");

    @Test
    void construyeUnCursoCompletoConTodosSusDatos() {
        Curso curso = new CursoBuilder()
                .setTitulo("Programación Java")
                .setProfesor(LUIS)
                .setDuracion(40)
                .setPrecio(120)
                .setDescripcion("Curso de Java 26")
                .build();

        assertEquals("Programación Java", curso.getTitulo());
        assertSame(LUIS, curso.getProfesor());
        assertEquals("Luis", curso.getProfesor().getNombre());
        assertEquals(40, curso.getDuracion());
        assertEquals(120, curso.getPrecio());
        assertEquals("Curso de Java 26", curso.getDescripcion());
        assertEquals("Programación Java", curso.toString());
    }

    @Test
    void rechazaTituloNuloVacioOSoloConEspacios() {
        List<String> titulosInvalidos = Arrays.asList(null, "", "   ");

        for (String titulo : titulosInvalidos) {
            IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                    () -> new CursoBuilder()
                            .setTitulo(titulo)
                            .setProfesor(LUIS)
                            .setDuracion(40)
                            .setPrecio(120)
                            .setDescripcion("Curso de Java 26")
                            .build());
            assertEquals("El título no puede estar vacío.", excepcion.getMessage());
        }
    }

    @Test
    void rechazaProfesorNulo() {
        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                () -> new CursoBuilder()
                        .setTitulo("Programación Java")
                        .setProfesor(null)
                        .setDuracion(40)
                        .setPrecio(120)
                        .setDescripcion("Curso de Java 26")
                        .build());

        assertEquals("El profesor es obligatorio.", excepcion.getMessage());
    }

    @Test
    void rechazaDuracionCeroONegativa() {
        List<Integer> duracionesInvalidas = Arrays.asList(0, -1);

        for (int duracion : duracionesInvalidas) {
            IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                    () -> new CursoBuilder()
                            .setTitulo("Programación Java")
                            .setProfesor(LUIS)
                            .setDuracion(duracion)
                            .setPrecio(120)
                            .setDescripcion("Curso de Java 26")
                            .build());
            assertEquals("La duración debe ser mayor que 0.", excepcion.getMessage());
        }
    }

    @Test
    void rechazaPrecioNegativo() {
        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                () -> new CursoBuilder()
                        .setTitulo("Programación Java")
                        .setProfesor(LUIS)
                        .setDuracion(40)
                        .setPrecio(-1)
                        .setDescripcion("Curso de Java 26")
                        .build());

        assertEquals("El precio no puede ser negativo.", excepcion.getMessage());
    }

    @Test
    void permitePrecioCeroParaConstruirUnCursoGratuito() {
        Curso curso = new CursoBuilder()
                .setTitulo("Curso gratuito")
                .setProfesor(LUIS)
                .setDuracion(10)
                .setPrecio(0)
                .setDescripcion("")
                .build();

        assertEquals("Curso gratuito", curso.getTitulo());
        assertSame(LUIS, curso.getProfesor());
        assertEquals(10, curso.getDuracion());
        assertEquals(0, curso.getPrecio());
        assertEquals("", curso.getDescripcion());
    }

    @Test
    void admiteDescripcionNulaOVaciaComoCadenaVacia() {
        Curso conDescripcionNula = new CursoBuilder()
                .setTitulo("Programación Java")
                .setProfesor(LUIS)
                .setDuracion(40)
                .setPrecio(120)
                .setDescripcion(null)
                .build();
        Curso conDescripcionVacia = new CursoBuilder()
                .setTitulo("Programación Java")
                .setProfesor(LUIS)
                .setDuracion(40)
                .setPrecio(120)
                .setDescripcion("")
                .build();

        assertEquals("", conDescripcionNula.getDescripcion());
        assertEquals("", conDescripcionVacia.getDescripcion());
    }
}
