package ecodelivery.model;

import ecodelivery.model.interfaces.Cargable;

/**
 * Bicicleta Eléctrica.
 * Implementa Cargable (es un vehículo eléctrico).
 * Tarifa = distanciaKm * TARIFA_POR_KM * factorDesgasteLlantas
 */
public class BicicletaElectrica extends Transporte implements Cargable {

    private static final double TARIFA_POR_KM = 8.0;
    private static final int BATERIA_MAXIMA = 100;
    private static final int CARGA_RAPIDA_INCREMENT = 40;

    private final double factorDesgasteLlantas; // 1.0 = normal, >1.0 = más desgaste
    private int nivelBateria;

    public BicicletaElectrica(String numeroSerie, double capacidadMaximaKg, double factorDesgasteLlantas) {
        super(numeroSerie, capacidadMaximaKg);
        if (factorDesgasteLlantas <= 0) {
            throw new IllegalArgumentException("El factor de desgaste debe ser positivo.");
        }
        this.factorDesgasteLlantas = factorDesgasteLlantas;
        this.nivelBateria = 80; // Inicia con 80% de batería
        getDiario().registrarEntrada("Bicicleta Eléctrica inicializada. Batería: " + nivelBateria + "%. Factor desgaste: " + factorDesgasteLlantas);
    }

    /**
     * Tarifa = distancia * TARIFA_POR_KM * factorDesgaste
     */
    @Override
    public double calcularTarifaBase(double distanciaKm, double pesoKg) {
        return distanciaKm * TARIFA_POR_KM * factorDesgasteLlantas;
    }

    @Override
    public String getTipoTransporte() {
        return "BicicletaElectrica";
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

    public double getFactorDesgasteLlantas() {
        return factorDesgasteLlantas;
    }
}
