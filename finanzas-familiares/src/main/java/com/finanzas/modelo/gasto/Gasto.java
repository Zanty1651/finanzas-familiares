package main.java.com.finanzas.modelo.gasto;

import java.time.LocalDate;

import main.java.com.finanzas.modelo.Transaccion;
import main.java.com.finanzas.modelo.Validable;

public class Gasto extends Transaccion implements Validable {

    public enum PrioridadGasto {
        ESENCIAL, IMPORTANTE, OPCIONAL, LUJO
    }

    private PrioridadGasto prioridad;
    private boolean estaAprobado;
    private String aprobadoPor;

    public Gasto(String descripcion, double monto, LocalDate fecha,
                 String categoria, PrioridadGasto prioridad) {
        super(descripcion, monto, fecha, categoria);
        this.prioridad = prioridad;
        this.estaAprobado = (prioridad == PrioridadGasto.ESENCIAL);
        this.aprobadoPor = estaAprobado ? "SISTEMA" : "PENDIENTE";
    }

    public Gasto(String descripcion, double monto, String categoria) {
        this(descripcion, monto, LocalDate.now(), categoria, PrioridadGasto.OPCIONAL);
    }

    @Override
    public String getTipo() { return "GASTO "; }

    @Override
    public boolean esValido() { return getMonto() > 0 && estaAprobado; }

    @Override
    public String getMensajeValidacion() {
        if (getMonto() <= 0) return "❌ Gasto inválido: monto no puede ser cero.";
        if (!estaAprobado) return "⚠️  Gasto pendiente de aprobación.";
        return "✅ Gasto válido y aprobado.";
    }

    public void aprobar(String aprobador) {
        this.estaAprobado = true;
        this.aprobadoPor = aprobador;
        System.out.printf("✅ Gasto '%s' aprobado por: %s%n", getDescripcion(), aprobador);
    }

    public void rechazar() {
        this.estaAprobado = false;
        System.out.printf("❌ Gasto '%s' rechazado.%n", getDescripcion());
    }

    public PrioridadGasto getPrioridad() { return prioridad; }
    public void setPrioridad(PrioridadGasto prioridad) { this.prioridad = prioridad; }
    public boolean isEstaAprobado() { return estaAprobado; }
    public String getAprobadoPor() { return aprobadoPor; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Prioridad: %-10s | Aprobado: %-10s",
                prioridad, aprobadoPor);
    }
}