package ecodelivery.model;

/**
 * Furgoneta de combustión.
 * Tarifa = BASE_FIJA + (distanciaKm * consumoPorKm * PRECIO_COMBUSTIBLE)
 */
public class Furgoneta extends Transporte {

    private static final double TARIFA_BASE_FIJA = 50.0;
    private static final double PRECIO_COMBUSTIBLE_POR_LITRO = 22.5; // MXN

    private final double consumoCombustiblePorKm; // litros/km

    public Furgoneta(String numeroSerie, double capacidadMaximaKg, double consumoCombustiblePorKm) {
        super(numeroSerie, capacidadMaximaKg);
        if (consumoCombustiblePorKm <= 0) {
            throw new IllegalArgumentException("El consumo de combustible debe ser positivo.");
        }
        this.consumoCombustiblePorKm = consumoCombustiblePorKm;
        getDiario().registrarEntrada("Furgoneta inicializada. Consumo: " + consumoCombustiblePorKm + " L/km.");
    }

    /**
     * Tarifa = BASE_FIJA + distancia * consumoPorKm * precioCombustible
     */
    @Override
    public double calcularTarifaBase(double distanciaKm, double pesoKg) {
        double recargoCombustible = distanciaKm * consumoCombustiblePorKm * PRECIO_COMBUSTIBLE_POR_LITRO;
        return TARIFA_BASE_FIJA + recargoCombustible;
    }

    @Override
    public String getTipoTransporte() {
        return "Furgoneta";
    }

    public double getConsumoCombustiblePorKm() {
        return consumoCombustiblePorKm;
    }
}
