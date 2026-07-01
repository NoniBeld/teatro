package com.reloj.ajustes;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Sistema de auditoría temporal matemático. Evita el exploit de alteración del reloj del sistema (Wall-Clock)
 * restando de manera absoluta el tiempo que el juego permaneció congelado por conjuros o pausas.
 */
public class LectorDeGanancia {

	
    public record ResultadoCalculoPasivo(
        long segundosEfectivosDeProduccionReal,
        double cantidadDeOroTotalGeneradoSinExploits
    ) {}

    /**
     * Calcula de forma algebraica las ganancias pasivas obtenidas desde el último cierre de sesión de forma segura.
     */
    public ResultadoCalculoPasivo calcularGananciaPasivaAuditada(
        LocalDateTime marcaDeTiempoDeCierreDeSesionAnterior,
   
        LocalDateTime marcaDeTiempoDeAperturaDeSesionActual,
        long totalDeTiempoEnMilisegundosPausadoPorConjuros,
        double tasaDeProduccionDeOroPorSegundoGlobal
    ) {
        long tiempoTotalTranscurridoEnSegundos = Duration.between(
            marcaDeTiempoDeCierreDeSesionAnterior, 
            marcaDeTiempoDeAperturaDeSesionActual
        ).toSeconds();

        long tiempoPausadoConvertidoASegundos = totalDeTiempoEnMilisegundosPausadoPorConjuros / 1000;
        long segundosEfectivosDeProduccionReal = tiempoTotalTranscurridoEnSegundos - tiempoPausadoConvertidoASegundos;

        // Blindaje absoluto de consistencia económica
        if (segundosEfectivosDeProduccionReal < 0) {
            segundosEfectivosDeProduccionReal = 0;
        }

        double cantidadDeOroTotalGeneradoSinExploits = segundosEfectivosDeProduccionReal * tasaDeProduccionDeOroPorSegundoGlobal;

        return new ResultadoCalculoPasivo(
            segundosEfectivosDeProduccionReal, 
            cantidadDeOroTotalGeneradoSinExploits
        );
    }
}