package ecodelivery.model;

import ecodelivery.model.interfaces.Cargable;

/**
 * Drone de reparto.
 * Implementa Cargable (es un vehículo eléctrico).
 * Tarifa = (pesoKg * FACTOR_PESO) + (altitudM * FACTOR_ALTITUD)
 */
public class Drone extends Transporte implements Cargable {

    private static final double FACTOR_PESO = 15.0;
    private static final double FACTOR_ALTITUD = 0.05;
    private static final int BATERIA_MAXIMA = 100;
    private static final int CARGA_RAPIDA_INCREMENT = 60;

    private final double altitudVueloMetros;
    private int nivelBateria;

    public Drone(String numeroSerie, double capacidadMaximaKg, double altitudVueloMetros) {
        super(numeroSerie, capacidadMaximaKg);
        if (altitudVueloMetros <= 0) {
            throw new IllegalArgumentException("La altitud de vuelo debe ser positiva.");
        }
        this.altitudVueloMetros = altitudVueloMetros;
        this.nivelBateria = 90;
        getDiario().registrarEntrada("Drone inicializado. Altitud: " + altitudVueloMetros + " m. Batería: " + nivelBateria + "%.");
    }

    /**
     * Tarifa = (peso * FACTOR_PESO) + (altitud * FACTOR_ALTITUD)
     * Fórmula compleja basada en peso y altitud de vuelo.
     */
    @Override
    public double calcularTarifaBase(double distanciaKm, double pesoKg) {
        return (pesoKg * FACTOR_PESO) + (altitudVueloMetros * FACTOR_ALTITUD);
    }

    @Override
    public String getTipoTransporte() {
        return "Drone";
    }

    // ── Implementación Cargable ──────────────────────────────────────────────

    @Override
    public void iniciarCargaRapida() {
        int nivelAnterior = nivelBateria;
        nivelBateria = Math.min(BATERIA_MAXIMA, nivelBateria + CARGA_RAPIDA_INCREMENT);
        getDiario().registrarEntrada(String.format(
                "Ciclo de carga rápida completado: %d%% → %d%%", nivelAnterior, nivelBateria));
        System.out.println("[CARGA RÁPIDA] " + getNumeroSerie() + ": batería " + nivelAnterior + "% → " + nivelBateria + "%");
    }

    @Override
    public int getNivelBateria() {
        return nivelBateria;
    }

    public double getAltitudVueloMetros() {
        return altitudVueloMetros;
    }
}
