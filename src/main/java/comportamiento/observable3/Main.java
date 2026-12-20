package comportamiento.observable3;

public class Main {

    // Guía. Ver cómo un emisor avisa a varios receptores mediante el mismo contrato.
    void main() {
        CanalYoutube canal = new CanalYoutube();

        Usuario u1 = new Usuario("Ana");
        Usuario u2 = new Usuario("Luis");

        canal.agregarSuscriptor(u1);
        canal.agregarSuscriptor(u2);

        canal.subirVideo("Patrón Observer explicado");
    }
}
