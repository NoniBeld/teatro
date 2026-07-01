package com.reloj.ajustes;

import java.util.Objects;

/**
 * Componente inmutable de datos puros (POD) que determina la posición espacio-temporal (4D)
 * y el ciclo biológico de envejecimiento de un ente en el escenario.
 */
public record ComponenteCronologico(
    long cantidadDeTicksDeEdadAcumulados,
    long cantidadDeTicksMaximosDeEsperanzaDeVida,
    EscalaTemporal escalaTemporalDeRazaOEntorno,
    double coordenadaXPosicionalCartesiana,
    double coordenadaYPosicionalCartesiana,
    double coordenadaZPosicionalCartesiana,
    double tiempoRelativoLocalDeLaEntidad
) {
    public ComponenteCronologico {
        Objects.requireNonNull(escalaTemporalDeRazaOEntorno, "La escala temporal de la raza o entorno no puede ser nula.");
        if (cantidadDeTicksDeEdadAcumulados < 0 || cantidadDeTicksMaximosDeEsperanzaDeVida < 0) {
            throw new IllegalArgumentException("Los contadores cronológicos de ticks no pueden ser valores negativos.");
        }
    }

    /**
     * Evalúa ontológicamente si el ciclo de vida biológico del ente ha concluido.
     */
    public boolean haConcluidoSuCicloDeVida() {
        return this.cantidadDeTicksDeEdadAcumulados >= this.cantidadDeTicksMaximosDeEsperanzaDeVida;
    }
}