package main.java.com.finanzas.modelo.ingreso;

import java.time.LocalDate;

import main.java.com.finanzas.modelo.Transaccion;
import main.java.com.finanzas.modelo.Validable;

public class Ingreso extends Transaccion implements Validable {

    public enum FuenteIngreso {
        SALARIO, FREELANCE, INVERSIONES, REGALO, BONO, OTRO
    }

    private FuenteIngreso fuente;
    private boolean esRecurrente;

    public Ingreso(String descripcion, double monto, LocalDate fecha,
                   String categoria, FuenteIngreso fuente, boolean esRecurrente) {
        super(descripcion, monto, fecha, categoria);
        this.fuente = fuente;
        this.esRecurrente = esRecurrente;
    }

    public Ingreso(String descripcion, double monto, String categoria) {
        this(descripcion, monto, LocalDate.now(), categoria, FuenteIngreso.OTRO, false);
    }

    @Override
    public String getTipo() { return "INGRESO"; }

    @Override
    public boolean esValido() {
        return getMonto() > 0 && getDescripcion() != null && !getDescripcion().isBlank();
    }

    @Override
    public String getMensajeValidacion() {
        if (!esValido()) return "❌ Ingreso inválido: monto o descripción incorrectos.";
        return "✅ Ingreso válido.";
    }

    public FuenteIngreso getFuente() { return fuente; }
    public void setFuente(FuenteIngreso fuente) { this.fuente = fuente; }
    public boolean isEsRecurrente() { return esRecurrente; }
    public void setEsRecurrente(boolean esRecurrente) { this.esRecurrente = esRecurrente; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Fuente: %-12s | Recurrente: %s",
                fuente, esRecurrente ? "Sí" : "No");
    }
}