package com.reloj.ajustes;


/**
 * Define los factores fijos de conversión y dilatación física para los entornos planetarios.
 * Proporciona un rendimiento óptimo al evitar cálculos algorítmicos complejos en el ciclo principal.
 */
public enum EscalaTemporal {
    TIERRA(1.0),
    LUNA(29.5),
    MARTE(1.027),
    VENUS(243.0),
    SOL(27.0);

    private final double factorDeDilatacionTemporalConstante;

    EscalaTemporal(double factorDeDilatacionTemporalConstante) {
        this.factorDeDilatacionTemporalConstante = factorDeDilatacionTemporalConstante;
    }

    public double obtenerFactorDeDilatacionTemporalConstante() {
        return this.factorDeDilatacionTemporalConstante;
    }
}