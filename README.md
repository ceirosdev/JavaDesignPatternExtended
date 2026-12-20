# JavaDesignPatternExtended

Proyecto didáctico en **Java 26** que implementa los patrones de diseño de la guía de la asignatura (1.º de DAM/DAW), junto con los retos de aplicación y un ERP académico multipatrón. Todo el código está organizado por familia de patrones, se ejecuta desde clases `Main` de ejemplo y se acompaña de tests con **JUnit 6**.

## Contenido

- **`src/main/java/creacionales/`**: Singleton, Factory Method, Abstract Factory, Builder y Prototype, con ejercicios y ejemplos propios.
- **`src/main/java/estructurales/`**: Adapter, Composite, Decorator, Facade y Proxy, con ejemplos y comparativas sin patrón.
- **`src/main/java/comportamiento/`**: Command, Observer, State, Strategy y Template Method, con ejercicios y ejemplos.
- **`src/main/java/retos/`**: Retos 1–8 de la guía (Builder, Adapter, Strategy, Composite, Observer, Command, Abstract Factory y Proxy + Decorator), un subpaquete descriptivo y una clase `Main` por reto.
- **`src/main/java/erp/`**: Reto 9, un ERP académico multipatrón que integra Singleton, Factory Method, Builder, Facade, Observer, Strategy, State, Command, Decorator y Proxy en `erp.Main`.
- **`src/test/java/`**: tests JUnit 6 en los mismos paquetes que el código que prueban, con captura y comprobación exacta de la salida de consola y aserciones de comportamiento.
- **`docs/Patrones_Java_Guia_Alumnado_Ampliada.md`**: guía de estudio y práctica de la asignatura.

La salida de consola y los comentarios del código están en español correcto. Los datos usados en los ejemplos son ficticios y las demostraciones no usan teclado, ficheros, red ni base de datos.

## Requisitos

- **JDK 26** (el proyecto configura el toolchain de Java 26).
- **Gradle 9.8** mediante el wrapper incluido (`gradlew`, `gradlew.bat` o `gradlew-jdk26.bat`).
- **JUnit 6** (se descarga automáticamente como dependencia de test).
- En Windows, `gradlew-jdk26.bat` fija `JAVA_HOME` a la ruta del JDK 26 del proyecto; si tu JDK está en otra ubicación, ajusta `org.gradle.java.home` en `gradle.properties` o usa `gradlew.bat` con tu propio `JAVA_HOME`.

## Compilar y probar

```bat
.\gradlew-jdk26.bat classes
.\gradlew-jdk26.bat test
.\gradlew-jdk26.bat check
```

En Linux/macOS o con Gradle instalado, usa `./gradlew` o `gradle` con un JDK 26 configurado como `JAVA_HOME`.

## Ejecutar un ejemplo

Tras compilar, ejecuta cualquier clase de entrada con su nombre cualificado:

```bat
java -cp build\classes\java\main creacionales.singleton.Singleton1
java -cp build\classes\java\main estructurales.adapter.Main
java -cp build\classes\java\main comportamiento.command.Main
java -cp build\classes\java\main retos.avisobiblioteca.Main
java -cp build\classes\java\main erp.Main
```

Cada subpaquete de `creacionales`, `estructurales`, `comportamiento` y `retos` tiene su propia clase de entrada (`Main` o la clase indicada en la guía) con su demostración independiente. También puedes ejecutar cualquier clase desde el IDE como aplicación Java.

## Estructura del proyecto

```text
.
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew / gradlew.bat / gradlew-jdk26.bat
├── docs/
│   └── Patrones_Java_Guia_Alumnado_Ampliada.md
└── src/
    ├── main/java/
    │   ├── creacionales/
    │   ├── estructurales/
    │   ├── comportamiento/
    │   ├── retos/
    │   └── erp/
    └── test/java/
        ├── creacionales/
        ├── estructurales/
        ├── comportamiento/
        ├── retos/
        └── erp/
```

Las fuentes son archivos Java normales con declaración `package`, clase pública y `void main()` de instancia (o `static void main()` cuando el diseño lo requiere). Las pruebas fijan la salida esperada línea a línea y comprueban el comportamiento mediante aserciones directas.

## Convenciones

- Cada ejercicio, ejemplo o reto vive en su propio subpaquete, conservando los nombres simples del inventario de la guía.
- Las salidas y los mensajes se muestran en español coherente y sin erratas.
- Los comentarios `// ` explican la intención del código y la responsabilidad de cada clase o método.
- No se usan dependencias externas fuera de JUnit para los tests.
