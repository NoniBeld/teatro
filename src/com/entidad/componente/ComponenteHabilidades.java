package com.entidad.componente;

import java.util.EnumSet;
import com.entidad.propiedad.habilidad.Habilidad;

/**
 * Componente de datos puros que almacena el catalogo de acciones y capacidades operativas
 * que el ente tiene "encendidas" en el Teatro, utilizando un vector de bits optimizado.
 */
public record ComponenteHabilidades(
    EnumSet<Habilidad> catalogoDeHabilidadesHabilitadas
) {
    /**
     * Constructor compacto para forzar la inmutabilidad de las capacidades habilitadas.
     */
    public ComponenteHabilidades {
        catalogoDeHabilidadesHabilitadas = EnumSet.copyOf(catalogoDeHabilidadesHabilitadas);
    }
}