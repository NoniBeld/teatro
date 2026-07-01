package com.teatro.sistema;

import com.entidad.componente.ComponenteAlma;
import com.entidad.propiedad.AtributoInmutable;
import com.entidad.propiedad.alma.Alma;
import java.util.EnumMap;
import java.util.Map;

/**
 * Sistema determinista centralizado que rige la evolucion y metamorfosis de los niveles en el Teatro.
 * Aplica el principio logico de Fibonacci para el escalado de experiencia y el bloqueo por umbrales
 * de nivel cien, doscientos, hasta el limite absoluto de noventa y nueve mil novecientos noventa y nueve.
 */
public final class SistemaCalculoProgreso {

    private static final int LIMITE_MAXIMO_ABSOLUTO_NIVEL = 99999;
    private static final int TAMAÑO_UMBRAL_SEGMENTADO = 100;

    /**
     * Calcula de forma dinamica y determinista la experiencia requerida para un nivel especifico
     * utilizando una variacion controlada de la sucesion de Fibonacci para evitar desbordamientos.
     * 
     * @param nivelObjetivo El nivel del cual se desea conocer el costo de experiencia.
     * @return Cantidad de puntos de experiencia relativos requeridos para rellenar la barra actual.
     */
    public static long calcularExperienciaRequeridaParaNivel(int nivelObjetivo) {
        if (nivelObjetivo <= 1) return 0L;
        if (nivelObjetivo == 2) return 1L;

        // Normalizar el nivel dentro de su barra o umbral independiente de 100 niveles
        int nivelRelativoDentroDelUmbral = ((nivelObjetivo - 1) % TAMAÑO_UMBRAL_SEGMENTADO) + 1;

        long valorFibonacciAnterior = 0L;
        long valorFibonacciActual = 1L;

        for (int indiceSucesion = 2; indiceSucesion <= nivelRelativoDentroDelUmbral; indiceSucesion++) {
            long temporal = valorFibonacciAnterior + valorFibonacciActual;
            valorFibonacciAnterior = valorFibonacciActual;
            valorFibonacciActual = temporal;
        }

        // Multiplicador base por el umbral de dificultad para escalar el reto del juego
        long factorDelUmbralDeDificultad = ((nivelObjetivo - 1) / TAMAÑO_UMBRAL_SEGMENTADO) + 1;
        return valorFibonacciActual * 10L * factorDelUmbralDeDificultad;
    }

    /**
     * Procesa la absorcion de experiencia evaluando los bloqueos biologicos de nivel de la entidad atacante.
     * 
     * @param componenteAlmaAnterior Estado actual inmutable del Alma de nuestra entidad.
     * @param nivelDelEnteAsesinado Nivel de la silueta enemiga que ha sido destruida en el escenario.
     * @param experienciaBaseEnemigo Puntos de experiencia base que otorga dicho actor.
     * @return Un nuevo ComponenteAlma con la progresion recalculada de forma inmutable.
     */
    public static ComponenteAlma procesarAbsorcionDeExperiencia(
        ComponenteAlma componenteAlmaAnterior,
        int nivelDelEnteAsesinado,
        long experienciaBaseEnemigo
    ) {
        int nivelActual = componenteAlmaAnterior.nivelActualDelEnte();
        
        // Anti-Exploit: Si el enemigo esta por debajo del umbral del nivel 100 actual del personaje, la ganancia es nula
        int umbralActualDelPersonaje = (nivelActual - 1) / TAMAÑO_UMBRAL_SEGMENTADO;
        int umbralDelEnemigoAsesinado = (nivelDelEnteAsesinado - 1) / TAMAÑO_UMBRAL_SEGMENTADO;

        if (umbralDelEnemigoAsesinado < umbralActualDelPersonaje && nivelActual > TAMAÑO_UMBRAL_SEGMENTADO) {
            return componenteAlmaAnterior; // Cero ganancias, obligando a buscar objetivos de mayor nivel
        }

        AtributoInmutable atributoExperienciaAnterior = componenteAlmaAnterior.mapaDeAtributosDelAlma().get(Alma.EXPERIENCIA);
        double nuevaExperienciaAcumulada = atributoExperienciaAnterior.valorActualDelAtributo() + experienciaBaseEnemigo;

        int nivelCalculado = nivelActual;
        int puntosLibresGanados = componenteAlmaAnterior.puntosDeHabilidadDisponiblesParaDistribucion();
        
        // Clonar el mapa de atributos para preparar las mutaciones automaticas por niveles pares
        Map<Alma, AtributoInmutable> nuevoMapaDeAtributosDelAlma = new EnumMap<>(componenteAlmaAnterior.mapaDeAtributosDelAlma());

        // Bucle de evaluacion determinista de subida de nivel
        while (nivelCalculado < LIMITE_MAXIMO_ABSOLUTO_NIVEL) {
            long experienciaRequeridaParaSiguienteNivel = calcularExperienciaRequeridaParaNivel(nivelCalculado + 1);
            
            if (nuevaExperienciaAcumulada >= experienciaRequeridaParaSiguienteNivel) {
                nivelCalculado++;
                nuevaExperienciaAcumulada -= experienciaRequeridaParaSiguienteNivel; // Consumir la barra de experiencia actual

                // Regla de Negocio: Validacion Par / Impar
                if (nivelCalculado % 2 != 0) {
                    // Nivel Impar: Otorga un punto libre para gastar en cualquier cosa en la UI de las butacas
                    puntosLibresGanados++;
                } else {
                    // Nivel Par: El sistema sube de forma automatica y fija atributos basicos (Ej: Salud y Vida)
                    AtributoInmutable saludPrevia = nuevoMapaDeAtributosDelAlma.get(Alma.SALUD);
                    nuevoMapaDeAtributosDelAlma.put(Alma.SALUD, new AtributoInmutable(
                        saludPrevia.valorActualDelAtributo() + 10.0, 
                        saludPrevia.valorMaximoPermitidoDelAtributo()
                    ));
                    
                    AtributoInmutable vidaPrevia = nuevoMapaDeAtributosDelAlma.get(Alma.VIDA);
                    nuevoMapaDeAtributosDelAlma.put(Alma.VIDA, new AtributoInmutable(
                        vidaPrevia.valorActualDelAtributo() + 5.0, 
                        vidaPrevia.valorMaximoPermitidoDelAtributo()
                    ));
                }
            } else {
                break;
            }
        }

        // Actualizar el atributo inmutable de experiencia con el remanente de la barra actual
        nuevoMapaDeAtributosDelAlma.put(Alma.EXPERIENCIA, new AtributoInmutable(
            nuevaExperienciaAcumulada,
            atributoExperienciaAnterior.valorMaximoPermitidoDelAtributo()
        ));

        return new ComponenteAlma(nuevoMapaDeAtributosDelAlma, nivelCalculado, puntosLibresGanados);
    }
}