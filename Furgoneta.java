package ecodelivery;

import ecodelivery.model.*;
import ecodelivery.model.interfaces.Cargable;
import ecodelivery.service.GestorFlota;
import ecodelivery.service.ProcesadorPedidos;

import java.util.List;

/**
 * Punto de entrada principal de EcoDelivery.
 * Demuestra todos los principios OOP solicitados.
 */
public class Ecodelivery {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║   EcoDelivery - Sistema de Flota  ║");
        System.out.println("╚══════════════════════════════════╝\n");

        // ── 1. Crear gestor central ──────────────────────────────────────────
        GestorFlota gestor = new GestorFlota();

        // ── 2. Crear transportes (Herencia + Polimorfismo) ───────────────────
        Drone drone1 = new Drone("DRN-001", 5.0, 120.0);       // cap 5kg, 120m altitud
        Drone drone2 = new Drone("DRN-002", 3.0, 80.0);

        BicicletaElectrica bici1 = new BicicletaElectrica("BIC-001", 15.0, 1.2);
        BicicletaElectrica bici2 = new BicicletaElectrica("BIC-002", 20.0, 1.0);

        Furgoneta fur1 = new Furgoneta("FUR-001", 200.0, 0.08);  // 0.08 L/km
        Furgoneta fur2 = new Furgoneta("FUR-002", 500.0, 0.12);

        // ── 3. Crear sucursales ──────────────────────────────────────────────
        Sucursal suc1 = new Sucursal("SUC01", "Sucursal Norte", "Ciudad de México");
        Sucursal suc2 = new Sucursal("SUC02", "Sucursal Sur", "Ciudad de México");
        Sucursal suc3 = new Sucursal("SUC03", "Sucursal Centro", "Guadalajara");

        // Agregación: asignar transportes a sucursales
        suc1.agregarTransporte(drone1);
        suc1.agregarTransporte(bici1);
        suc2.agregarTransporte(fur1);
        suc2.agregarTransporte(drone2);
        suc3.agregarTransporte(bici2);
        suc3.agregarTransporte(fur2);

        gestor.registrarSucursal(suc1);
        gestor.registrarSucursal(suc2);
        gestor.registrarSucursal(suc3);

        System.out.println();

        // ── 4. Demostrar Polimorfismo con calcularTarifaBase ─────────────────
        System.out.println("=== POLIMORFISMO - Cálculo de tarifas ===");
        Transporte[] flota = { drone1, bici1, fur1 };
        for (Transporte t : flota) {
            System.out.printf("%-20s → Tarifa (10km, 2kg): $%.2f%n",
                    t.getTipoTransporte() + "[" + t.getNumeroSerie() + "]",
                    t.calcularTarifaBase(10.0, 2.0));
        }
        System.out.println();

        // ── 5. Demostrar interfaz Cargable ───────────────────────────────────
        System.out.println("=== INTERFAZ Cargable - Carga rápida en SUC01 ===");
        gestor.cargarTodosElectricos("SUC01");
        System.out.println();

        // ── 6. Demostrar encapsulación - intento de sobrecarga ───────────────
        System.out.println("=== ENCAPSULACIÓN - Rechazo de sobrecarga ===");
        try {
            drone1.cargarPaquete(999.0); // Debe fallar
        } catch (IllegalStateException e) {
            System.out.println("[CONTROLADO] " + e.getMessage());
        }
        System.out.println();

        // ── 7. Demostrar Composición - diario de mantenimiento ───────────────
        System.out.println("=== COMPOSICIÓN - Diario de mantenimiento ===");
        System.out.println(drone1.getDiario());

        // ── 8. Demostrar Agregación - cierre de sucursal ─────────────────────
        System.out.println("=== AGREGACIÓN - Cierre de sucursal ===");
        System.out.println("Transportes en SUC03 antes del cierre: " + suc3.getTransportes().size());
        gestor.cerrarSucursal("SUC03", "SUC02");
        System.out.println("Transportes en SUC02 tras reasignación: " + gestor.buscarSucursal("SUC02").getTransportes().size());
        System.out.println();

        // ── 9. Procesar archivo de pedidos ────────────────────────────────────
        System.out.println("=== PROCESAMIENTO DE PEDIDOS ===");
        ProcesadorPedidos procesador = new ProcesadorPedidos(gestor);

        String rutaPedidos = "src/main/resources/pedidos.txt";
        String rutaReporte = "reporte_diario.txt";

        List<ResultadoPedido> resultados = procesador.procesarArchivo(rutaPedidos);
        procesador.generarReporte(resultados, rutaReporte);

        System.out.println("\nSistema EcoDelivery finalizado correctamente.");
    }
}
