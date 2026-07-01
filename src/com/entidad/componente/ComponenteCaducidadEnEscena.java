package com.entidad.componente;

/**
 * Registra el ciclo de vida de un Ente tirado en el escenario del teatro.
 * Controla el tiempo exacto antes de que el objeto se considere desecho para los Slimes.
 */
public record ComponenteCaducidadEnEscena(
    long ticksActualesDeVida,
    long ticksMaximosAntesDeCaducar,
    boolean esConsideradoBasuraOlorosa
) {
    /**
     * Helper funcional para decrementar el tiempo de forma inmutable en el loop.
     */
    public ComponenteCaducidadEnEscena decrementarVida(long ticksTranscurridos) {
        long nuevaVida = Math.max(0, this.ticksActualesDeVida - ticksTranscurridos);
        return new ComponenteCaducidadEnEscena(
            nuevaVida, 
            this.ticksMaximosAntesDeCaducar, 
            nuevaVida == 0
        );
    }
}