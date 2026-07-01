Bienvenido al repositorio central de desarrollo de Kronikas, un motor de simulación relativista y videojuego de tipo Tower Defense e interfaces diegéticas desarrollado en Java 25 Puro, sin el uso de bibliotecas o entornos de trabajo (frameworks) externos.La arquitectura del software está diseñada bajo los principios estrictos de la Programación Orientada a Datos (DOP) y el patrón Sistema de Entidades y Componentes (ECS), separando de manera absoluta el estado inmutable de los actores de los sistemas lógicos que ejecutan las funciones del guion.

🏛️ Filosofía y Paradigmas del MotorPureza Absoluta del Lenguaje: Cero dependencias externas. Toda la lógica de simulación, parseo de comandos, renderizado de gráficos y control del tiempo se ejecuta utilizando las API nativas del Kit de Desarrollo de Java (JDK 25).Encapsulamiento Teatral: El ciclo de vida del juego se concibe como una función teatral. El módulo central (teatro) actúa como el escenario físico, donde las ventanas gráficas son las Butacas, los comandos son el Guion, y los componentes del juego son los Actores que ejecutan acciones de forma síncrona.Inmutabilidad DOP Radical: Los componentes atómicos se modelan exclusivamente mediante estructuras inmutables (records). Los sistemas no modifican los datos directamente; calculan las transformaciones lógicas y reemplazan los registros viejos por nuevas instancias en los vectores de memoria del gestor de entidades.

🌌 Características de Ingeniería (Ecosistema 4D)1. Motor Crono-Relativista y Blindaje contra Alteraciones (Anti-Exploit)El tiempo en el motor no es un flujo lineal plano. El paso del tiempo se calcula mediante constantes fijas indexadas en la enumeración EscalaTemporal, simulando la dilatación temporal de diferentes realidades o planos astronómicos:Realidad PlanetariaFactor de Dilatación Temporal ConstanteTierra$1.0$ (Tiempo Estándar de Referencia)Marte$1.027$ (Ciclo de Rotación Sol)Luna$29.5$ (Dilatación por Ciclo Lunar Completo)Venus$243.0$ (Rotación Extremadamente Ralentizada)Sol$27.0$ (Fuerza de Rotación Diferencial Media)Las coordenadas de cada ente se expresan en un espacio vectorial tetra-dimensional: $Vector4(x, y, z, t)$, donde la variable $t$ representa el tiempo relativo acumulado por la entidad.

🔐 Blindaje del Lector de Ganancias: Para evitar fraudes mediante la manipulación del reloj del sistema operativo, el motor implementa un sistema de marcas de tiempo dobles en el archivo teatro.txt. Al cargar la partida, el sistema cruza el tiempo real del reloj físico (Wall-Clock) contra el tiempo neto acumulado, deduciendo vectorialmente los periodos en estado de Tiempo Nulo (PAUSA_GLOBAL o conjuros de congelación). Si el residuo matemático es negativo, la economía pasiva se anula automáticamente.

2. Inventario Recursivo Estructurado en MatrioskaUtilizando una variante pura del patrón de diseño Composite, todo en la simulación es un Ente. Como consecuencia directa, cualquier entidad tiene la capacidad de contener a otra de forma infinitamente recursiva. Un gigante de las rocas puede almacenar duendes en su componente de inventario, y una catapulta necrótica recolecta y almacena los cadáveres del escenario para utilizarlos como munición balística en su siguiente ciclo de disparo.

3. La Metamorfosis Visual y la IA de Conducta EspejoEl avance del juego se divide en dos paradigmas artísticos gobernados por el nivel de progreso del teatro:Niveles 1 al 19 (Teatro de Sombras): Estética minimalista de alta eficiencia gráfica basada en siluetas y sombras negras vectoriales proyectadas sobre fondos amarillos desgastados empleando Graphics2D. Los enemigos derrotados se sientan físicamente en las sillas de la interfaz, forzando al jugador a gastar recursos en ampliar la capacidad de las butacas o construir palcos.Nivel 20 o Superior (Evolución 2.5D): El escenario muta hacia una perspectiva axonométrica tridimensional con palcos cenitales elevados, desbloqueando la conciencia plena de los edificios y permitiendo que ejecuten conjuros autónomos.El Portal del Espejo: Al ingresar al portal final, el jugador se enfrenta a una sombra de sí mismo. La Inteligencia Artificial enemiga se autoprograma analizando, parseando y replicando los patrones históricos guardados en el archivo log de comandos que el usuario digitó previamente en el Atril de control.

📂 Esquema de Paquetes y Módulos del ProyectoEl código fuente se organiza de forma modular bajo el sistema de módulos de Java (JPMS), estructurado bajo la siguiente jerarquía de directorios en 

D:\Archivos\NoniBeld\tower\teatro\src:Plaintextteatro
└───src
    │   module-info.java (Descriptor de Modulos y Reglas de Encapsulamiento)
    │
    └───com
        ├───main
        │       package-info.java (Punto de Entrada: Presentador del Ciclo de Vida)
        │
        ├───entidad
        │   ├───propiedad (Componentes Atomicos Inmutables del ECS)
        │   │   ├───alma       (Experiencia, Niveles, Puntos de Progreso)
        │   │   ├───cuerpo     (Fuerza, Agilidad, Vida Maxima, Ataque, Daño)
        │   │   ├───espiritu   (Magia, Voluntad, Miedo, Flags de Bits)
        │   │   ├───mente      (Inteligencia, Sabiduria)
        │   │   ├───sentido    (Vision Diurna, Vision Nocturna, Rangos)
        │   │   └───habilidad  (Vectores de bits mediante EnumSet)
        │   └───tipo (Clasificacion Categoria Exclusiva de Entes)
        │       ├───estructura (Edificios Pasivos y Torres Autonomas)
        │       ├───magia      (Conjuros y Entidades Efimeras)
        │       ├───objeto     (Items Modificadores de Atributos)
        │       └───unidad     (Actores con Capacidad de Movimiento e IA)
        │
        ├───reloj (Infraestructura de Gestion Cronologica y Temporizadores)
        │   ├───kronos         (Ticker de Reloj Maestro de Sistema)
        │   ├───cronometro     (Medidores de Tiempo de Invocaciones Activas)
        │   ├───local          (Reloj Visual Digital y Mecanica de Arcoiris)
        │   ├───mundial        (Timestamp Absoluto de Persistencia)
        │   ├───planetario     (Dilatacion y Calendario Relativista)
        │   └───temporizador   (Cooldowns de Habilidades y Competencias)
        │
        ├───teatro (El Escenario Fisico y la Logistica de la Escena)
        │   └───esenario
        │       ├───clima      (Modelos Probabilisticos Estadisticos)
        │       ├───ubicacion  (Interpolacion Lineal de Rutas A -> B)
        │       └───utileria   (Escenografia Estatica Inicial)
        │
        ├───herramienta (Utilerias, Excepciones y Logica de Comandos del Guion)
        │   ├───anotacion
        │   ├───excepcion
        │   ├───debug
        │   │   ├───consola    (Atril de Entrada de Texto Natural)
        │   │   └───loger      (Escritura del Historial de Comandos para la IA)
        │   └───logger (Sistemas Auxiliares de la Funcion)
        │       ├───boletero   (Monedero de Divisas y Balances de Oro/Esencia)
        │       ├───camerinos  (Gestion de Sprites y Estados de Actores)
        │       └───orquesta   (Audio Diegetico, Hilos de Sonido y Efectos)
        │
        └───ui (Butacas: Ventanas Transparentes, Layouts y UX de Arrastrar y Soltar)

🛠️ Plan Maestro de Desarrollo (Roadmap)El desarrollo comercial de Kronikas está planificado rigurosamente en cinco fases consecutivas:Fase I: El Esqueleto (Estado Actual): Inicialización de la estructura modular, declaración de todos los registros inmutables de componentes en com.entidad.propiedad y el motor del reloj maestro relativista de la simulación.Fase II: El Escenario: Construcción de la interfaz gráfica base utilizando Java Swing y Graphics2D. Implementación del renderizado inicial de siluetas, el reloj digital con cambio de color cíclico por hilos y el icono dinámico de escritorio.Fase III: La IA de Conducta: Programación del parser de lenguaje natural del Atril de Comandos, estructuración del sistema de almacenamiento de logs de comandos y entrenamiento del algoritmo espejo para el combate final del portal.Fase IV: Pulido Diegético: Integración de la orquesta de audio nativo, menús inmersivos tipo atril/partitura, la mecánica de fusión de objetos (Merge) e inventarios interactivos con arrastrar y soltar referencias de memoria.Fase V: Preparación para Lanzamiento (Steam Ready): Empaquetado del entorno de ejecución de Java mediante jpackage para generar un instalador ejecutable (.exe) nativo, soporte de resoluciones nativas de PC y optimización final de subprocesos concurrentes seguros.

💻 Instrucciones para DesarrolladoresConvención de Nombres: Todas las variables, métodos y componentes deben utilizar nombres completos explícitos en estilo camelCase. Las abreviaciones de nombres están completamente prohibidas para asegurar que el código sea auto-documentado (ejemplo mandatorio: experienciaAcumuladaPorCombate).Concurrencia Segura en la Interfaz: Toda interacción, renderizado de gráficos o modificación visual de los componentes de las Butacas debe enviarse de manera asíncrona y segura al hilo de ejecución de Swing utilizando la instrucción nativa:Javajavax.swing.SwingUtilities.invokeLater(() -> {
    // Ejecución de renderizado o actualización diegetica de la UI
});
El rumbo del diseño ha quedado perfectamente documentado y amarrado en la raíz de nuestro espacio de trabajo.