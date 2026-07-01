/**
 * Descriptor del modulo principal para el motor de simulacion determinista Kronikas.
 * Configura el acceso estricto al sistema de ventanas nativo y la visibilidad
 * del ecosistema del Teatro de Automatas.
 */
module teatro {
    // Requerimiento mandatorio para el uso de la interfaz grafica diegetica:
    // Swing, Graphics2D, Buffers de Imagenes, Eventos de Mouse/Teclado y el Sistema de Audio.
    requires java.desktop;

    // ============================================================================
    // EXPORTACIONES (Permite a otros modulos acceder a las firmas publicas)
    // ============================================================================
    
    // El Orquestador Principal y Ciclo de Vida
    exports com.main;
    
    // El Núcleo Crono-Relativista y Relojes Planetarios
    exports com.reloj;
    exports com.reloj.kronos;
    exports com.reloj.cronometro;
    exports com.reloj.local;
    exports com.reloj.mundial;
    exports com.reloj.planetario;
    exports com.reloj.planetario.calendario;
    exports com.reloj.temporizador;
    
    // El Núcleo de Datos Inmutables del ECS (Componentes de Datos Puros)
    exports com.entidad.propiedad;
    exports com.entidad.propiedad.alma;
    exports com.entidad.propiedad.cuerpo;
    exports com.entidad.propiedad.espiritu;
    exports com.entidad.propiedad.mente;
    exports com.entidad.propiedad.sentido;
    exports com.entidad.propiedad.habilidad;
    exports com.entidad.tipo;
    exports com.entidad.tipo.estructura;
    exports com.entidad.tipo.magia;
    exports com.entidad.tipo.objeto;
    exports com.entidad.tipo.unidad;
    
    // El Escenario, Clima, Biomas e Iluminación por Sectores
    exports com.teatro;
    exports com.teatro.esenario;
    exports com.teatro.esenario.clima;
    exports com.teatro.esenario.ubicacion;
    exports com.teatro.esenario.utileria;
    
    // Herramientas de Depuración y el Atril de Comandos (Guion)
    exports com.herramienta;
    exports com.herramienta.anotacion;
    exports com.herramienta.debug;
    exports com.herramienta.debug.consola;
    exports com.herramienta.debug.loger;
    exports com.herramienta.debug.main;
    exports com.herramienta.excepcion;
    
    // El Orquestador del Audio, los Camerinos y el Boletero Financiero
    exports com.herramienta.logger;
    exports com.herramienta.logger.boletero;
    exports com.herramienta.logger.camerinos;
    exports com.herramienta.logger.director;
    exports com.herramienta.logger.funcion;
    exports com.herramienta.logger.orquesta;
    exports com.herramienta.logger.utileria;
    
    // Las Butacas y las Ventanas Flotantes Transparentes de Usuario
    exports com.ui;

    // ============================================================================
    // APERTURAS (Permite acceso profundo via Reflexion para Persistencia y Guardado)
    // ============================================================================
    
    // Abrimos los componentes atómicos para que el LectorDeGanancias y el sistema
    // de archivos 'teatro.txt' puedan mapear y serializar los records sin romper la inmutabilidad.
    opens com.entidad.propiedad.alma;
    opens com.entidad.propiedad.cuerpo;
    opens com.entidad.propiedad.espiritu;
    opens com.entidad.propiedad.mente;
    opens com.entidad.propiedad.sentido;
    opens com.entidad.propiedad.habilidad;
    opens com.reloj.kronos;
    opens com.teatro.esenario;
}