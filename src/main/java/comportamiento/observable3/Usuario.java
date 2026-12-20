package comportamiento.observable3;

import static java.lang.IO.println;

// Guía. Relación con Suscriptor. En el diagrama, «implementa».
class Usuario implements Suscriptor {

    private String nombre;

    public Usuario(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(String video) {
        println(nombre + " ha recibido el aviso del nuevo vídeo: " + video);
    }
}
