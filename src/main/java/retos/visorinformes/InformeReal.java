package retos.visorinformes;

import static java.lang.IO.println;

public class InformeReal implements Informe {

    private final String nombre;

    public InformeReal(String nombre) {
        this.nombre = nombre;
        println("Cargando informe: " + nombre);
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public String obtenerContenido() {
        return "Contenido del informe: " + nombre;
    }
}
