package estructurales.adapter2;

import static java.lang.IO.println;

// Paso 5: En el método main, utiliza el adaptador para convertir la distancia de kilómetros a millas
public class Main {
    // Guía. Detectar un parámetro redundante mediante el recorrido del dato.
    void main() {
        // Crear una distancia en kilómetros
        double kilometros = 10;
        Kilometros kilometrosTemp = new Kilometros(kilometros);

        // Crear un adaptador y pasar los kilómetros a millas
        DistanciaAdapter adapter = new DistanciaAdapter(kilometrosTemp);

        // Utilizar el adaptador para convertir kilómetros a millas; aquí se realiza la conversión
        double millasTemp = adapter.convertKilometrosAMillas(kilometrosTemp.getValue());

        // Imprimir el resultado.
        println("La distancia en kilómetros es: " + kilometros);
        println("La distancia en millas es: " + millasTemp);
    }
}
