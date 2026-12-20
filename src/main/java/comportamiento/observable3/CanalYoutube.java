package comportamiento.observable3;

import static java.lang.IO.println;

import java.util.ArrayList;
import java.util.List;

// Guía. Relación con Suscriptor. En el diagrama, «notifica el título».
class CanalYoutube {

    private List<Suscriptor> suscriptores = new ArrayList<>();

    public void agregarSuscriptor(Suscriptor s) {
        suscriptores.add(s);
    }

    public void subirVideo(String titulo) {
        println("Nuevo vídeo subido: " + titulo);
        notificar(titulo);
    }

    private void notificar(String video) {
        for (Suscriptor s : suscriptores) {
            s.actualizar(video);
        }
    }
}
