package com.entidad.componente;

import com.entidad.propiedad.AtributoInmutable;
import com.entidad.propiedad.sentido.Sentido;
import java.util.EnumMap;
import java.util.Map;

/**
 * Componente de datos puros que encapsula las magnitudes perceptivas y de intercambio del ente
 * utilizando un mapa optimizado basado en el enum original Sentido.
 */
public record ComponenteSentido(
    Map<Sentido, AtributoInmutable> mapaDeAtributosDelSentido
) {
    public ComponenteSentido {
        mapaDeAtributosDelSentido = Map.copyOf(new EnumMap<>(mapaDeAtributosDelSentido));
    }
}