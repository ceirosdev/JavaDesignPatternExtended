package creacionales.abstractfactory;

import static java.lang.IO.println;

// Interfaz para el producto abstracto ProfesorFp
// Guía. Contrato que comparten los tipos que implementan ProfesorFp.
interface ProfesorFp {
    void describirProfesor();
}

// Interfaz para el producto abstracto AlumnoFp
// Guía. Contrato que comparten los tipos que implementan AlumnoFp.
interface AlumnoFp {
    void describirAlumnor();
}

// Interfaz para la fábrica abstracta CentroFp
// Guía. Contrato que comparten los tipos que implementan CentroFp.
interface CentroFp {
    ProfesorFp crearProfesor();

    AlumnoFp crearAlumno();
}

// Implementación concreta de la fábrica de alumnos y profesores
// Guía. Relación con CentroFp. En el diagrama, «implementan».
class CentroFpSanitaria implements CentroFp {
    @Override
    public ProfesorFp crearProfesor() {
        return new ProfesorFpSanitaria();
    }

    @Override
    public AlumnoFp crearAlumno() {
        return new AlumnoFpSanitaria();
    }
}

// Implementación concreta de profesor de la rama sanitaria
// Guía. Relación con ProfesorFp, AlumnoFp. En el diagrama, «cumplen sus contratos».
class ProfesorFpSanitaria implements ProfesorFp {
    @Override
    public void describirProfesor() {
        println("Este profesor es de la rama sanitaria.");
    }
}

// Implementación concreta de alumno de la rama sanitaria
// Guía. Relación con ProfesorFp, AlumnoFp. En el diagrama, «cumplen sus contratos».
class AlumnoFpSanitaria implements AlumnoFp {
    @Override
    public void describirAlumnor() {
        println("Este alumno es de la rama sanitaria.");
    }
}

// Implementación concreta de la fábrica de la rama informática
// Guía. Relación con CentroFp. En el diagrama, «implementan».
class CentroFpInformatica implements CentroFp {
    @Override
    public ProfesorFp crearProfesor() {
        return new ProfesorFpInformatica();
    }

    @Override
    public AlumnoFp crearAlumno() {
        return new AlumnoFpInformatica();
    }
}

// Implementación concreta de profesor de la rama informática
// Guía. Relación con ProfesorFp, AlumnoFp. En el diagrama, «cumplen sus contratos».
class ProfesorFpInformatica implements ProfesorFp {
    @Override
    public void describirProfesor() {
        println("Este profesor es de la rama informática.");
    }
}

// Implementación concreta de alumno de la rama informática
// Guía. Relación con ProfesorFp, AlumnoFp. En el diagrama, «cumplen sus contratos».
class AlumnoFpInformatica implements AlumnoFp {
    @Override
    public void describirAlumnor() {
        println("Este alumno es de la rama informática.");
    }
}

// Implementación concreta de la fábrica de la rama administrativa
// Guía. Relación con CentroFp. En el diagrama, «implementan».
class CentroFpAdministrativa implements CentroFp {
    @Override
    public ProfesorFp crearProfesor() {
        return new ProfesorFpAdministrativa();
    }

    @Override
    public AlumnoFp crearAlumno() {
        return new AlumnoFpAdministrativa();
    }
}

// Implementación concreta de profesor de la rama administrativa
// Guía. Relación con ProfesorFp, AlumnoFp. En el diagrama, «cumplen sus contratos».
class ProfesorFpAdministrativa implements ProfesorFp {
    @Override
    public void describirProfesor() {
        println("Este profesor es de la rama administrativa.");
    }
}

// Implementación concreta de alumno de la rama administrativa
// Guía. Relación con ProfesorFp, AlumnoFp. En el diagrama, «cumplen sus contratos».
class AlumnoFpAdministrativa implements AlumnoFp {
    @Override
    public void describirAlumnor() {
        println("Este alumno es de la rama administrativa.");
    }
}

// Ejemplo de uso
public class abstractfactory3 {
    // Guía. Identificar una fábrica de familia aunque el cliente declare clases concretas.
    void main() {
        // Rama sanitaria
        CentroFpSanitaria ramasanitaria = new CentroFpSanitaria();

        ProfesorFp profesorFpsanitaria = ramasanitaria.crearProfesor();
        AlumnoFp alumnoFpSanitaria = ramasanitaria.crearAlumno();

        profesorFpsanitaria.describirProfesor();
        alumnoFpSanitaria.describirAlumnor();

        // Rama informática
        CentroFpInformatica ramainformatica = new CentroFpInformatica();

        ProfesorFp profesorFpinformatica = ramainformatica.crearProfesor();
        AlumnoFp alumnoFpinformatica = ramainformatica.crearAlumno();

        profesorFpinformatica.describirProfesor();
        alumnoFpinformatica.describirAlumnor();

        // Rama administrativa
        CentroFpAdministrativa ramaAdministrativa = new CentroFpAdministrativa();

        ProfesorFp profesorFpAdministrativa = ramaAdministrativa.crearProfesor();
        AlumnoFp alumnoFpAdministrativa = ramaAdministrativa.crearAlumno();

        profesorFpAdministrativa.describirProfesor();
        alumnoFpAdministrativa.describirAlumnor();
    }
}
