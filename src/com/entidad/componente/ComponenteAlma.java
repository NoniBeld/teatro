package com.entidad.componente;

import com.entidad.propiedad.AtributoInmutable;
import com.entidad.propiedad.alma.Alma;
import java.util.EnumMap;
import java.util.Map;

/**
 * Registro de datos puros que almacena el estado existencial del Ente. 
 * Es completamente inmutable y delega los calculos a los sistemas del juego.
 */
public record ComponenteAlma(
    Map<Alma, AtributoInmutable> mapaDeAtributosDelAlma,
    int nivelActualDelEnte,
    int puntosDeHabilidadDisponiblesParaDistribucion
) {
    public ComponenteAlma {
        mapaDeAtributosDelAlma = Map.copyOf(new EnumMap<>(mapaDeAtributosDelAlma));
    }
}