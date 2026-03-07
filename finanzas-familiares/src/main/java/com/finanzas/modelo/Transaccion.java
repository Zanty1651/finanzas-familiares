package main.java.com.finanzas.modelo;

import java.time.LocalDate;
import java.util.UUID;

public abstract class Transaccion {

    private final String id;
    private String descripcion;
    private double monto;
    private LocalDate fecha;
    private String categoria;

    public Transaccion(String descripcion, double monto, LocalDate fecha, String categoria) {
        if (monto <= 0) throw new IllegalArgumentException("El monto debe ser mayor a cero.");
        if (descripcion == null || descripcion.isBlank()) throw new IllegalArgumentException("La descripción no puede estar vacía.");

        this.id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.descripcion = descripcion;
        this.monto = monto;
        this.fecha = fecha != null ? fecha : LocalDate.now();
        this.categoria = categoria != null ? categoria : "Sin categoría";
    }

    public abstract String getTipo();

    public String getId() { return id; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public double getMonto() { return monto; }
    public void setMonto(double monto) {
        if (monto <= 0) throw new IllegalArgumentException("El monto debe ser mayor a cero.");
        this.monto = monto;
    }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    @Override
    public String toString() {
        return String.format("[%s] ID:%-8s | %-20s | $%10.2f | %s | Cat: %s",
                getTipo(), id, descripcion, monto, fecha, categoria);
    }
}