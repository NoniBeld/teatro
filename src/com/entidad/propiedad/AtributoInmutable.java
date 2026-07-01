package com.entidad.propiedad;

/**
 * Registro inmutable que representa la magnitud numerica de un concepto en el motor utilizando precision doble.
 * Parchea de forma automatica y preventiva cualquier desbordamiento superior o inferior provocado por acumulacion
 * de bonificadores o fusiones (Merge), garantizando que el valor jamas rompa el limite maximo de noventa y nueve
 * mil novecientos noventa y nueve unidades ni su contraparte simetrica negativa.
 */
public record AtributoInmutable(
    double valorActualDelAtributo,
    double valorMaximoPermitidoDelAtributo
) {
    /**
     * Limite maximo absoluto e inmutable que el motor permitira para cualquier estadistica con bonificadores incluidos.
     */
    private static final double LIMITE_MAXIMO_ABSOLUTO_DEL_MOTOR = 99999.0;

    /**
     * Constructor canonico personalizado para interceptar y normalizar los valores antes de la instanciacion.
     * Aplica un bucle de mitigacion si las sumas de bonificadores intentan corromper los limites del hardware.
     */
    public AtributoInmutable {
        // 1. Validar y acotar preventivamente el techo maximo permitido configurado por el componente
        if (valorMaximoPermitidoDelAtributo <= 0.0) {
            valorMaximoPermitidoDelAtributo = 1.0;
        } else if (valorMaximoPermitidoDelAtributo > LIMITE_MAXIMO_ABSOLUTO_DEL_MOTOR) {
            valorMaximoPermitidoDelAtributo = LIMITE_MAXIMO_ABSOLUTO_DEL_MOTOR;
        }

        // 2. Establecer el rango simetrico inverso para la vida negativa o corrupcion mística
        double limiteMinimoNegativoSimetrico = -valorMaximoPermitidoDelAtributo;

        // 3. Bucle logico de control y reduccion para el desbordamiento superior (Overflow)
        // Si la suma de modificadores excede el limite, el bucle drena el excedente hasta estabilizarlo en el tope.
        if (valorActualDelAtributo > valorMaximoPermitidoDelAtributo) {
            while (valorActualDelAtributo > valorMaximoPermitidoDelAtributo) {
                double excesoDeMagnitud = valorActualDelAtributo - valorMaximoPermitidoDelAtributo;
                valorActualDelAtributo -= excesoDeMagnitud;
            }
        }

        // 4. Bucle logico de control y reduccion para el desbordamiento inferior (Underflow)
        // Si el dano inverso o profanacion supera el limite negativo, el bucle absorbe el exceso.
        if (valorActualDelAtributo < limiteMinimoNegativoSimetrico) {
            while (valorActualDelAtributo < limiteMinimoNegativoSimetrico) {
                double excesoDeDegradacion = limiteMinimoNegativoSimetrico - valorActualDelAtributo;
                valorActualDelAtributo += excesoDeDegradacion;
            }
        }
    }
}