package ecodelivery.model.interfaces;

/**
 * Interfaz que deben implementar todos los transportes eléctricos.
 * Define el contrato para iniciar un ciclo de carga rápida.
 */
public interface Cargable {

    /**
     * Inicia un ciclo de carga rápida para el transporte eléctrico.
     */
    void iniciarCargaRapida();

    /**
     * Retorna el nivel actual de batería (0-100).
     */
    int getNivelBateria();
}
