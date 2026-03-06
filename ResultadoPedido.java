package ecodelivery.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Diario de Mantenimiento interno e inseparable de cada transporte.
 * Ciclo de vida ligado al transporte (Composición).
 */
public class DiarioMantenimiento {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final String numeroSerieTransporte;
    private final List<String> entradas;

    public DiarioMantenimiento(String numeroSerieTransporte) {
        this.numeroSerieTransporte = numeroSerieTransporte;
        this.entradas = new ArrayList<>();
        registrarEntrada("Diario de mantenimiento creado para transporte: " + numeroSerieTransporte);
    }

    /**
     * Registra una nueva entrada con timestamp automático.
     */
    public void registrarEntrada(String descripcion) {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        entradas.add("[" + timestamp + "] " + descripcion);
    }

    public List<String> getEntradas() {
        return Collections.unmodifiableList(entradas);
    }

    public String getNumeroSerieTransporte() {
        return numeroSerieTransporte;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Diario de Mantenimiento - Transporte: ").append(numeroSerieTransporte).append(" ===\n");
        entradas.forEach(e -> sb.append(e).append("\n"));
        return sb.toString();
    }
}
