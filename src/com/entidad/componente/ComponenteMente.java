package com.entidad.componente;

import com.entidad.propiedad.AtributoInmutable;
import com.entidad.propiedad.mente.Mente;
import java.util.EnumMap;
import java.util.Map;

/**
 * Componente de datos puros que encapsula las magnitudes cognitivas del ente
 * utilizando un mapa optimizado basado en el enum original Mente.
 */
public record ComponenteMente(
    Map<Mente, AtributoInmutable> mapaDeAtributosDeLaMente
) {
    public ComponenteMente {
        mapaDeAtributosDeLaMente = Map.copyOf(new EnumMap<>(mapaDeAtributosDeLaMente));
    }
}