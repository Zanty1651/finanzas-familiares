package main.java.com.finanzas.modelo.ingreso;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import main.java.com.finanzas.modelo.Reportable;

public class GestorIngresos implements Reportable {

    private final List<Ingreso> ingresos = new ArrayList<>();

    public void agregar(Ingreso ingreso) {
        if (ingreso == null || !ingreso.esValido()) {
            System.out.println("⚠️  No se pudo agregar el ingreso.");
            return;
        }
        ingresos.add(ingreso);
        System.out.printf("✅ Ingreso registrado: %s ($%.2f)%n",
                ingreso.getDescripcion(), ingreso.getMonto());
    }

    public List<Ingreso> obtenerTodos() { return new ArrayList<>(ingresos); }

    public List<Ingreso> obtenerPorCategoria(String categoria) {
        return ingresos.stream()
                .filter(i -> i.getCategoria().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());
    }

    public List<Ingreso> obtenerRecurrentes() {
        return ingresos.stream()
                .filter(Ingreso::isEsRecurrente)
                .collect(Collectors.toList());
    }

    @Override
    public void mostrarResumen() {
        System.out.println("\n📈 ===== RESUMEN DE INGRESOS =====");
        if (ingresos.isEmpty()) {
            System.out.println("   No hay ingresos registrados.");
            return;
        }
        ingresos.forEach(i -> System.out.println("   " + i));
        System.out.printf("   TOTAL INGRESOS: $%.2f%n", calcularTotal());
        System.out.println("=================================");
    }

    @Override
    public double calcularTotal() {
        return ingresos.stream().mapToDouble(Ingreso::getMonto).sum();
    }

    public int contarIngresos() { return ingresos.size(); }
}