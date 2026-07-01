package com.entidad.componente;

import com.entidad.propiedad.AtributoInmutable;
import com.entidad.propiedad.cuerpo.Cuerpo;
import java.util.EnumMap;
import java.util.Map;

/**
 * Componente de datos puros que encapsula las magnitudes fisicas y materiales del ente
 * utilizando un mapa optimizado basado en el enum original Cuerpo.
 */
public record ComponenteCuerpo(
    Map<Cuerpo, AtributoInmutable> mapaDeAtributosDelCuerpo
) {
    /**
     * Constructor compacto para blindar que el mapa sea inmutable y contenga todas las propiedades corporales.
     */
    public ComponenteCuerpo {
        mapaDeAtributosDelCuerpo = Map.copyOf(new EnumMap<>(mapaDeAtributosDelCuerpo));
    }
}