package com.teatro.sistema;

import com.entidad.componente.ComponenteCaducidadEnEscena;
import com.entidad.componente.ComponenteInventario;
import com.entidad.componente.ComponenteAlma;
import java.util.List;
import java.util.ArrayList;

/**
 * Administra el ciclo biologico destructivo de los Slimes en segundo plano.
 * Si el jugador no usa la habilidad "Recoger", los Slimes limpian la escena, mutan y atacan.
 */
public final class SistemaEntropiaComeBasura {

    private static final int CAPACIDAD_MAXIMA_DIGESTION_SLIME = 5;

    /**
     * Monitorea y actualiza todos los objetos perecederos en el mapa del teatro.
     * 
     * @param listaComponentesCaducidad Lista de control de tiempo de los objetos tirados.
     * @param ticksTicksDelReloj Ticks transcurridos dictados por la EscalaTemporal del mapa.
     */
    public static List<ComponenteCaducidadEnEscena> actualizarCaducidadDeObjetos(
        List<ComponenteCaducidadEnEscena> listaComponentesCaducidad, 
        long ticksTicksDelReloj
    ) {
        List<ComponenteCaducidadEnEscena> listaActualizada = new ArrayList<>();
        for (ComponenteCaducidadEnEscena componente : listaComponentesCaducidad) {
            listaActualizada.add(componente.decrementarVida(ticksTicksDelReloj));
        }
        return List.copyOf(listaActualizada);
    }

    /**
     * Logica de alimentacion del Slime. Si come de mas, muta su Alma y Cuerpo para destruir el Teatro.
     * 
     * @param inventarioSlime El componente Matrioska de almacenamiento del Slime.
     * @param almaSlime Datos de nivel del Slime.
     * @return true si el Slime ha alcanzado masa critica y debe desatar una oleada destructiva.
     */
    public static boolean evaluarSaturacionYMutacionDeSlime(
        ComponenteInventario inventarioSlime, 
        ComponenteAlma almaSlime
    ) {
        // Contar cuantos restos organicos u orbes se ha comido el Slime actual
        int cantidadDeObjetosDevorados = inventarioSlime.contenidos().size();

        // Si el jugador se quedo AFK y el Slime supero el limite, muta e inicia el colapso
        if (cantidadDeObjetosDevorados >= CAPACIDAD_MAXIMA_DIGESTION_SLIME) {
            System.out.println("[ALERTA TEATRO] Un Slime comebasura ha mutado por negligencia del jugador.");
            return true; 
        }
        return false;
    }
}