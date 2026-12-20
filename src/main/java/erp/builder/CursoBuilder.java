package erp.builder;

import erp.cursos.Curso;
import erp.usuarios.Profesor;

// Builder que construye un Curso paso a paso y valida sus datos obligatorios.
public class CursoBuilder {

    private String titulo;
    private Profesor profesor;
    private int duracion;
    private int precio;
    private String descripcion = "";

    public CursoBuilder setTitulo(String titulo) {
        this.titulo = titulo;
        return this;
    }

    public CursoBuilder setProfesor(Profesor profesor) {
        this.profesor = profesor;
        return this;
    }

    public CursoBuilder setDuracion(int duracion) {
        this.duracion = duracion;
        return this;
    }

    public CursoBuilder setPrecio(int precio) {
        this.precio = precio;
        return this;
    }

    public CursoBuilder setDescripcion(String descripcion) {
        this.descripcion = descripcion == null ? "" : descripcion;
        return this;
    }

    public Curso build() {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío.");
        }
        if (profesor == null) {
            throw new IllegalArgumentException("El profesor es obligatorio.");
        }
        if (duracion <= 0) {
            throw new IllegalArgumentException("La duración debe ser mayor que 0.");
        }
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        return new Curso(titulo, profesor, duracion, precio, descripcion);
    }
}
