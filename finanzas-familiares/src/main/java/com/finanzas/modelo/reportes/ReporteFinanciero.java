package main.java.com.finanzas.modelo.reportes;

import java.time.LocalDate;
import java.time.Month;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import main.java.com.finanzas.modelo.Transaccion;
import main.java.com.finanzas.modelo.gasto.GestorGastos;
import main.java.com.finanzas.modelo.ingreso.GestorIngresos;

public class ReporteFinanciero {

    private final GestorIngresos gestorIngresos;
    private final GestorGastos gestorGastos;
    private final String nombreFamilia;

    public ReporteFinanciero(String nombreFamilia,
                              GestorIngresos gestorIngresos,
                              GestorGastos gestorGastos) {
        this.nombreFamilia = nombreFamilia;
        this.gestorIngresos = gestorIngresos;
        this.gestorGastos = gestorGastos;
    }

    public void mostrarReporteGeneral() {
        double totalIngresos = gestorIngresos.calcularTotal();
        double totalGastos   = gestorGastos.calcularTotal();
        double balance       = totalIngresos - totalGastos;
        double porcentajeGastado = totalIngresos > 0 ? (totalGastos / totalIngresos) * 100 : 0;

        System.out.println("\n╔══════════════════════════════════════════════════╗");
        System.out.printf( "║  📊 REPORTE FINANCIERO FAMILIAR - %s%n", nombreFamilia);
        System.out.printf( "║  Generado: %s%n", LocalDate.now());
        System.out.println("╠══════════════════════════════════════════════════╣");
        System.out.printf( "║  💰 Total Ingresos:  $%,.2f%n", totalIngresos);
        System.out.printf( "║  💸 Total Gastos:    $%,.2f%n", totalGastos);
        System.out.println("║  ──────────────────────────────────────────────");
        System.out.printf( "║  %s Balance:        $%,.2f%n", balance >= 0 ? "✅" : "🔴", balance);
        System.out.printf( "║  📉 %% Gastado:       %.1f%%%n", porcentajeGastado);
        System.out.println("╚══════════════════════════════════════════════════╝");
        mostrarBarraProgreso(porcentajeGastado);

        if (balance < 0)
            System.out.println("  ⚠️  ALERTA: Los gastos superan los ingresos.");
        else if (porcentajeGastado > 80)
            System.out.println("  ⚠️  ALERTA: Se ha gastado más del 80% de los ingresos.");
    }

    public void mostrarReportePorCategorias() {
        System.out.println("\n📂 ===== REPORTE POR CATEGORÍAS =====");
        Map<String, Double> gastosPorCategoria = gestorGastos.obtenerAprobados().stream()
                .collect(Collectors.groupingBy(
                        Transaccion::getCategoria,
                        Collectors.summingDouble(Transaccion::getMonto)));

        gastosPorCategoria.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach(e -> System.out.printf("   %-20s $%,.2f%n", e.getKey(), e.getValue()));

        if (gastosPorCategoria.isEmpty()) System.out.println("   Sin datos de gastos.");
        System.out.println("=====================================");
    }

    public void mostrarTopGastos(int top) {
        System.out.printf("%n💸 ===== TOP %d GASTOS =====%n", top);
        gestorGastos.obtenerAprobados().stream()
                .sorted(Comparator.comparingDouble(Transaccion::getMonto).reversed())
                .limit(top)
                .forEach(g -> System.out.println("   " + g));
        System.out.println("==========================");
    }

    public void mostrarFlujoPorMes() {
        System.out.println("\n📅 ===== FLUJO MENSUAL =====");
        List<Transaccion> todas = Stream.concat(
                gestorIngresos.obtenerTodos().stream(),
                gestorGastos.obtenerAprobados().stream()
        ).sorted(Comparator.comparing(Transaccion::getFecha)).collect(Collectors.toList());

        Map<Month, Map<String, Double>> flujoPorMes = new LinkedHashMap<>();
        todas.forEach(t -> {
            Month mes = t.getFecha().getMonth();
            flujoPorMes.computeIfAbsent(mes, k -> new HashMap<>());
            String clave = t.getTipo().trim().equals("INGRESO") ? "ingresos" : "gastos";
            flujoPorMes.get(mes).merge(clave, t.getMonto(), Double::sum);
        });

        flujoPorMes.forEach((mes, datos) -> {
            double ing = datos.getOrDefault("ingresos", 0.0);
            double gas = datos.getOrDefault("gastos", 0.0);
            System.out.printf("   %-12s | Ingresos: $%,10.2f | Gastos: $%,10.2f | Balance: $%,10.2f%n",
                    mes, ing, gas, ing - gas);
        });

        if (flujoPorMes.isEmpty()) System.out.println("   Sin transacciones.");
        System.out.println("===========================");
    }

    public void mostrarEstadisticas() {
        OptionalDouble promedioGasto   = gestorGastos.obtenerAprobados().stream().mapToDouble(Transaccion::getMonto).average();
        OptionalDouble promedioIngreso = gestorIngresos.obtenerTodos().stream().mapToDouble(Transaccion::getMonto).average();

        System.out.println("\n📊 ===== ESTADÍSTICAS =====");
        System.out.printf("   Nro. Ingresos:        %d%n", gestorIngresos.contarIngresos());
        System.out.printf("   Nro. Gastos:          %d%n", gestorGastos.contarGastos());
        System.out.printf("   Promedio por Ingreso: $%,.2f%n", promedioIngreso.orElse(0));
        System.out.printf("   Promedio por Gasto:   $%,.2f%n", promedioGasto.orElse(0));
        System.out.printf("   Saldo Disponible:     $%,.2f%n", gestorGastos.getSaldoDisponible());
        System.out.println("===========================");
    }

    private void mostrarBarraProgreso(double porcentaje) {
        int llenos = (int) Math.min(porcentaje / 5, 20);
        String barra = "█".repeat(llenos) + "░".repeat(20 - llenos);
        String color = porcentaje > 90 ? "🔴" : porcentaje > 70 ? "🟡" : "🟢";
        System.out.printf("  %s [%s] %.1f%% gastado%n", color, barra, porcentaje);
    }
}