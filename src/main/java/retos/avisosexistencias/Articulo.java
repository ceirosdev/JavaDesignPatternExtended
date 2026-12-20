package retos.avisosexistencias;

import java.util.ArrayList;
import java.util.List;

public class Articulo {

    private int existencias;
    // Lista ordenada con deduplicación por identidad (==) para conservar el orden de
    // registro y distinguir dos instancias distintas del mismo tipo de receptor.
    private final List<ReceptorExistencias> receptores = new ArrayList<>();

    public Articulo(int existenciasIniciales) {
        this.existencias = existenciasIniciales;
    }

    public void registrar(ReceptorExistencias receptor) {
        for (ReceptorExistencias registrado : receptores) {
            if (registrado == receptor) {
                return;
            }
        }
        receptores.add(receptor);
    }

    public void retirar(ReceptorExistencias receptor) {
        for (int i = 0; i < receptores.size(); i++) {
            if (receptores.get(i) == receptor) {
                receptores.remove(i);
                return;
            }
        }
    }

    public void cambiarExistencias(int nuevasExistencias) {
        if (nuevasExistencias == existencias) {
            return;
        }
        existencias = nuevasExistencias;
        for (ReceptorExistencias receptor : receptores) {
            receptor.actualizar(existencias);
        }
    }

    public int getExistencias() {
        return existencias;
    }
}
