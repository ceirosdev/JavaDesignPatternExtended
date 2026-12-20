package creacionales.abstractfactory;

import static java.lang.IO.println;

// Interfaz para el producto abstracto Silla
// Guía. Contrato que comparten los tipos que implementan Silla.
interface Silla {
    void describir();
}

// Interfaz para el producto abstracto Sofá
// Guía. Contrato que comparten los tipos que implementan Sofa.
interface Sofa {
    void describir();
}

// Guía. Contrato que comparten los tipos que implementan Mesa.
interface Mesa {
    void describir();
}

// Guía. Contrato que comparten los tipos que implementan Lampara.
interface Lampara {
    void describirLampara();
}

// Interfaz para la fábrica abstracta de muebles
// Guía. Contrato que comparten los tipos que implementan FabricaMuebles.
interface FabricaMuebles {
    Silla crearSilla();

    Sofa crearSofa();

    Mesa crearMesa();

    Lampara crearLampara();
}

// Implementación concreta de la fábrica de muebles de estilo moderno
// Guía. Relación con FabricaMuebles. En el diagrama, «implementan».
class FabricaMueblesModernos implements FabricaMuebles {
    @Override
    public Silla crearSilla() {
        return new SillaModerna();
    }

    @Override
    public Sofa crearSofa() {
        return new SofaModerno();
    }

    @Override
    public Mesa crearMesa() {
        return new MesaModerna();
    }

    @Override
    public Lampara crearLampara() {
        return new LamparaModerna();
    }
}

// Implementación concreta de la fábrica de muebles de estilo victoriano
// Guía. Relación con FabricaMuebles. En el diagrama, «implementan».
class FabricaMueblesVictorianos implements FabricaMuebles {
    @Override
    public Silla crearSilla() {
        return new SillaVictoriana();
    }

    @Override
    public Sofa crearSofa() {
        return new SofaVictoriana();
    }

    @Override
    public Mesa crearMesa() {
        return new MesaVictoriana();
    }

    @Override
    public Lampara crearLampara() {
        return new LamparaVictoriana();
    }
}

// Implementación concreta del producto Silla moderna
// Guía. Relación con Silla, Sofa / Mesa, Lampara. En el diagrama, «cada pieza cumple su
// contrato».
class SillaModerna implements Silla {
    @Override
    public void describir() {
        println("Esta es una silla moderna.");
    }
}

// Implementación concreta del producto Sofá moderno
// Guía. Relación con Silla, Sofa / Mesa, Lampara. En el diagrama, «cada pieza cumple su
// contrato».
class SofaModerno implements Sofa {
    @Override
    public void describir() {
        println("Este es un sofá moderno.");
    }
}

// Guía. Relación con Silla, Sofa / Mesa, Lampara. En el diagrama, «cada pieza cumple su
// contrato».
class MesaModerna implements Mesa {
    @Override
    public void describir() {
        println("Esta es una mesa moderna.");
    }
}

// Guía. Relación con Silla, Sofa / Mesa, Lampara. En el diagrama, «cada pieza cumple su
// contrato».
class LamparaModerna implements Lampara {
    @Override
    public void describirLampara() {
        println("Esta es una lámpara moderna.");
    }
}

// Implementación concreta del producto Silla victoriana
// Guía. Relación con Silla, Sofa / Mesa, Lampara. En el diagrama, «cada pieza cumple su
// contrato».
class SillaVictoriana implements Silla {
    @Override
    public void describir() {
        println("Esta es una silla victoriana.");
    }
}

// Implementación concreta del producto Sofá victoriano
class SofaVictoriana implements Sofa {
    @Override
    public void describir() {
        println("Este es un sofá victoriano.");
    }
}

// Implementación concreta del producto Mesa victoriana
// Guía. Relación con Silla, Sofa / Mesa, Lampara. En el diagrama, «cada pieza cumple su
// contrato».
class MesaVictoriana implements Mesa {
    @Override
    public void describir() {
        println("Esta es una mesa victoriana.");
    }
}

// Guía. Relación con Silla, Sofa / Mesa, Lampara. En el diagrama, «cada pieza cumple su
// contrato».
class LamparaVictoriana implements Lampara {
    @Override
    public void describirLampara() {
        println("Esta es una lámpara victoriana.");
    }
}

// Ejemplo de uso
public class abstractfactory1 {
    // Guía. Reconocer dónde se garantiza la compatibilidad entre productos de una familia.
    void main() {
        // Crear una fábrica de muebles modernos
        FabricaMuebles fabricaModernos = new FabricaMueblesModernos();
        FabricaMuebles fabricavictoriano = new FabricaMueblesVictorianos();

        // Utilizar la fábrica para crear muebles modernos
        Silla sillaModerna = fabricaModernos.crearSilla();
        Sofa sofaModerno = fabricaModernos.crearSofa();
        Mesa mesaModerna = fabricaModernos.crearMesa();
        Lampara lamparaModerna = fabricaModernos.crearLampara();

        sillaModerna.describir();
        sofaModerno.describir();
        mesaModerna.describir();
        lamparaModerna.describirLampara();

        // Muebles victorianos
        Silla sillavictoriano = fabricavictoriano.crearSilla();
        Sofa sofavictoriano = fabricavictoriano.crearSofa();
        Mesa mesavictoriano = fabricavictoriano.crearMesa();
        Lampara lamparavictoriana = fabricavictoriano.crearLampara();

        sillavictoriano.describir();
        sofavictoriano.describir();
        mesavictoriano.describir();
        lamparavictoriana.describirLampara();
    }
}
