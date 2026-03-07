package main.java.com.finanzas.modelo.categorias;

import java.util.UUID;

public class Categoria {

    public enum TipoCategoria { INGRESO, GASTO, MIXTA }

    private final String id;
    private String nombre;
    private String descripcion;
    private String icono;
    private TipoCategoria tipo;
    private double presupuestoMensual;

    public Categoria(String nombre, String descripcion, String icono,
                     TipoCategoria tipo, double presupuestoMensual) {
        this.id = UUID.randomUUID().toString().substring(0, 5).toUpperCase();
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.icono = icono;
        this.tipo = tipo;
        this.presupuestoMensual = presupuestoMensual;
    }

    public Categoria(String nombre, TipoCategoria tipo) {
        this(nombre, "", "📂", tipo, 0);
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getIcono() { return icono; }
    public void setIcono(String icono) { this.icono = icono; }
    public TipoCategoria getTipo() { return tipo; }
    public double getPresupuestoMensual() { return presupuestoMensual; }
    public void setPresupuestoMensual(double presupuesto) { this.presupuestoMensual = presupuesto; }
    public boolean tienePresupuesto() { return presupuestoMensual > 0; }

    @Override
    public String toString() {
        String presupuesto = tienePresupuesto() ? String.format("$%.2f", presupuestoMensual) : "Sin límite";
        return String.format("%s %-20s | Tipo: %-7s | Presupuesto: %s",
                icono, nombre, tipo, presupuesto);
    }
}