package com.reloj.ajustes;


/**
 * Orquestador central del ritmo del juego. Controla las pausas de Factor Cero
 * y los estados temporales globales de forma determinista.
 */
public class SistemaDeTiempoMaestro {
    private double factorDeDilatacionTemporalGlobal = 1.0;
    private long marcaDeTiempoDeUltimoTickRealMilisegundos = System.currentTimeMillis();
    private long acumuladorDeTiempoPausadoRealMilisegundos = 0;

    /**
     * Actualiza el delta de tiempo real del sistema, acumulando las pausas si el factor es cero.
     */
    public double procesarTickTemporalYObtenerDelta() {
        long marcaDeTiempoActualMilisegundos = System.currentTimeMillis();
        long deltaDeTiempoRealTranscurrido = marcaDeTiempoActualMilisegundos - this.marcaDeTiempoDeUltimoTickRealMilisegundos;
        this.marcaDeTiempoDeUltimoTickRealMilisegundos = marcaDeTiempoActualMilisegundos;

        if (this.factorDeDilatacionTemporalGlobal <= 0.0) {
            this.acumuladorDeTiempoPausadoRealMilisegundos += deltaDeTiempoRealTranscurrido;
            return 0.0;
        }

        return deltaDeTiempoRealTranscurrido * this.factorDeDilatacionTemporalGlobal;
    }

    public void activarPausaDeFactorCero() {
        this.factorDeDilatacionTemporalGlobal = 0.0;
    }

    public void restaurarFlujoTemporalNormal() {
        this.factorDeDilatacionTemporalGlobal = 1.0;
    }

    public long obtenerAcumuladorDeTiempoPausadoRealMilisegundos() {
        return this.acumuladorDeTiempoPausadoRealMilisegundos;
    }

    public double obtenerFactorDeDilatacionTemporalGlobal() {
        return this.factorDeDilatacionTemporalGlobal;
    }
}