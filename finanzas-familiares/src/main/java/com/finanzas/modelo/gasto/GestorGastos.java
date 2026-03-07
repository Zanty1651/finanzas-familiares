package main.java.com.finanzas.modelo.gasto;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import main.java.com.finanzas.modelo.Reportable;

public class GestorGastos implements Reportable {

    private final List<Gasto> gastos = new ArrayList<>();
    private double saldoDisponible;

    public GestorGastos(double saldoInicial) {
        this.saldoDisponible = saldoInicial;
    }

    public boolean agregar(Gasto gasto) {
        if (gasto == null) return false;

        if (!gasto.isEstaAprobado()) {
            System.out.printf("⚠️  El gasto '%s' requiere aprobación.%n", gasto.getDescripcion());
            gastos.add(gasto);
            return false;
        }
        if (gasto.getMonto() > saldoDisponible) {
            System.out.printf("❌ SALDO INSUFICIENTE para '%s'. Requerido: $%.2f | Disponible: $%.2f%n",
                    gasto.getDescripcion(), gasto.getMonto(), saldoDisponible);
            return false;
        }
        gastos.add(gasto);
        saldoDisponible -= gasto.getMonto();
        System.out.printf("✅ Gasto registrado: '%s' ($%.2f). Saldo restante: $%.2f%n",
                gasto.getDescripcion(), gasto.getMonto(), saldoDisponible);
        return true;
    }

    public void actualizarSaldo(double nuevoSaldo) { this.saldoDisponible = nuevoSaldo; }

    public List<Gasto> obtenerPendientes() {
        return gastos.stream().filter(g -> !g.isEstaAprobado()).collect(Collectors.toList());
    }

    public List<Gasto> obtenerAprobados() {
        return gastos.stream().filter(Gasto::isEstaAprobado).collect(Collectors.toList());
    }

    public List<Gasto> obtenerTodos() { return new ArrayList<>(gastos); }

    public List<Gasto> obtenerPorCategoria(String categoria) {
        return gastos.stream()
                .filter(g -> g.getCategoria().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());
    }

    @Override
    public void mostrarResumen() {
        System.out.println("\n📉 ===== RESUMEN DE GASTOS =====");
        if (gastos.isEmpty()) {
            System.out.println("   No hay gastos registrados.");
            return;
        }
        gastos.forEach(g -> System.out.println("   " + g));
        System.out.printf("   TOTAL GASTOS:      $%.2f%n", calcularTotal());
        System.out.printf("   SALDO DISPONIBLE:  $%.2f%n", saldoDisponible);
        System.out.println("================================");
    }

    @Override
    public double calcularTotal() {
        return gastos.stream().filter(Gasto::isEstaAprobado)
                .mapToDouble(Gasto::getMonto).sum();
    }

    public double getSaldoDisponible() { return saldoDisponible; }
    public int contarGastos() { return gastos.size(); }
}