package creacionales.factoryMethodPersona;

// Implementación de fábrica para profesores
// Guía. Relación con Fabrica. En el diagrama, «extiende».
class FabricaProfesor extends Fabrica {

    @Override
    public Persona crearPersona() {
        return new Profesor();
    }
}
