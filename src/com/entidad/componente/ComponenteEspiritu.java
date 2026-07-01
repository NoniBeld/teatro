package com.entidad.componente;

import com.entidad.propiedad.AtributoInmutable;
import com.entidad.propiedad.espiritu.Espiritu;
import java.util.EnumMap;
import java.util.Map;

/**
 * Componente de datos puros que encapsula las magnitudes energeticas y misticas del ente
 * utilizando un mapa optimizado basado en el enum original Espiritu.
 */
public record ComponenteEspiritu(
    Map<Espiritu, AtributoInmutable> mapaDeAtributosDelEspiritu
) {
    public ComponenteEspiritu {
        mapaDeAtributosDelEspiritu = Map.copyOf(new EnumMap<>(mapaDeAtributosDelEspiritu));
    }
}