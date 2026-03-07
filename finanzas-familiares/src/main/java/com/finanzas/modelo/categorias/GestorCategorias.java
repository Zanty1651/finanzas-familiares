package main.java.com.finanzas.modelo.categorias;

import java.util.*;
import java.util.stream.Collectors;

public class GestorCategorias {

    private final Map<String, Categoria> categorias = new LinkedHashMap<>();

    public GestorCategorias() {
        cargarCategoriasPredeterminadas();
    }

    private void cargarCategoriasPredeterminadas() {
        agregar(new Categoria("Salario",       "Ingresos laborales",    "💼", Categoria.TipoCategoria.INGRESO, 0));
        agregar(new Categoria("Freelance",     "Trabajo independiente", "💻", Categoria.TipoCategoria.INGRESO, 0));
        agregar(new Categoria("Inversiones",   "Rendimientos",          "📈", Categoria.TipoCategoria.INGRESO, 0));
        agregar(new Categoria("Alimentación",  "Comida y mercado",      "🛒", Categoria.TipoCategoria.GASTO, 500000));
        agregar(new Categoria("Transporte",    "Movilidad",             "🚗", Categoria.TipoCategoria.GASTO, 200000));
        agregar(new Categoria("Salud",         "Médicos y medicamentos","🏥", Categoria.TipoCategoria.GASTO, 300000));
        agregar(new Categoria("Educación",     "Colegios y cursos",     "📚", Categoria.TipoCategoria.GASTO, 400000));
        agregar(new Categoria("Entretenimiento","Ocio y diversión",     "🎮", Categoria.TipoCategoria.GASTO, 150000));
        agregar(new Categoria("Servicios",     "Agua, luz, internet",   "💡", Categoria.TipoCategoria.GASTO, 250000));
        agregar(new Categoria("Otros",         "Sin categorizar",       "📂", Categoria.TipoCategoria.MIXTA, 0));
    }

    public void agregar(Categoria categoria) {
        categorias.put(categoria.getNombre().toLowerCase(), categoria);
    }

    public Optional<Categoria> buscarPorNombre(String nombre) {
        return Optional.ofNullable(categorias.get(nombre.toLowerCase()));
    }

    public List<Categoria> obtenerPorTipo(Categoria.TipoCategoria tipo) {
        return categorias.values().stream()
                .filter(c -> c.getTipo() == tipo || c.getTipo() == Categoria.TipoCategoria.MIXTA)
                .collect(Collectors.toList());
    }

    public List<String> obtenerNombres() { return new ArrayList<>(categorias.keySet()); }

    public void listarCategorias() {
        System.out.println("\n🗂️  ===== CATÁLOGO DE CATEGORÍAS =====");
        categorias.values().forEach(c -> System.out.println("   " + c));
        System.out.println("=====================================");
    }

    public boolean superaPresupuesto(String nombreCategoria, double montoActual) {
        return buscarPorNombre(nombreCategoria)
                .filter(Categoria::tienePresupuesto)
                .map(c -> montoActual > c.getPresupuestoMensual())
                .orElse(false);
    }
}