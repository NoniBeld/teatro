package com.entidad.propiedad.ubicacion;

/**
 * Registro inmutable que define la posicion de cualquier actor o escenografia en el espacio relativista del teatro.
 * Implementa el modelo matematico Vector4(x, y, z, t) con precision de double.
 */
public record CoordenadaUniversal4D(
    double coordenadaX,
    double coordenadaY,
    double coordenadaZ,
    double tiempoRelativoLocalActivo
) {
    /**
     * Constructor compacto para inicializar la coordenada de forma segura.
     */
    public CoordenadaUniversal4D {
        if (tiempoRelativoLocalActivo < 0.0) {
            throw new IllegalArgumentException("El tiempo relativo local activo de una coordenada universal no puede retroceder al pasado negativo.");
        }
    }
}