package retos.avisosexistencias;

public class Main {

    // Patrón Observer: desacopla el stock del artículo de los receptores (panel y
    // registro de auditoría), que se registran y retiran en ejecución y reciben el
    // nuevo valor solo cuando cambia, una vez por receptor activo aunque se haya
    // registrado dos veces.
    void main() {
        Articulo articulo = new Articulo(10);
        PanelExistencias panel = new PanelExistencias();
        RegistroAuditoria registro = new RegistroAuditoria();

        articulo.registrar(panel);
        articulo.registrar(panel);
        articulo.registrar(registro);

        articulo.cambiarExistencias(7);
        articulo.retirar(panel);
        articulo.cambiarExistencias(4);
        articulo.cambiarExistencias(4);
    }
}
