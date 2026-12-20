package estructurales.adapter2;

// Paso 4: Implementa el adaptador DistanciaAdapter para adaptar Kilometros a DistanciaConverter
// Guía. Relación con DistanciaConverter. En el diagrama, «implementa».
class DistanciaAdapter implements DistanciaConverter {
    private Kilometros kilometros;

    public DistanciaAdapter(Kilometros kilometros) {
        this.kilometros = kilometros;
    }

    @Override
    public double convertKilometrosAMillas(double kilometrosValue) {
        return new KmAMillasConverter().convertKilometrosAMillas(kilometros.getValue());
    }
}
