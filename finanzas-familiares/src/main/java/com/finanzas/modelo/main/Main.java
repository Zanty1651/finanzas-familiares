package main.java.com.finanzas.modelo.main;

import java.time.LocalDate;

import main.java.com.finanzas.modelo.categorias.GestorCategorias;
import main.java.com.finanzas.modelo.gasto.Gasto;
import main.java.com.finanzas.modelo.gasto.GestorGastos;
import main.java.com.finanzas.modelo.ingreso.GestorIngresos;
import main.java.com.finanzas.modelo.ingreso.Ingreso;
import main.java.com.finanzas.modelo.reportes.ReporteFinanciero;
import main.java.com.finanzas.modelo.roles.Administrador;
import main.java.com.finanzas.modelo.roles.Consultor;
import main.java.com.finanzas.modelo.roles.GestorUsuarios;
import main.java.com.finanzas.modelo.roles.Usuario;

public class Main {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║  💰 SISTEMA DE FINANZAS FAMILIARES v1.0  ║");
        System.out.println("╚══════════════════════════════════════════╝");

        // 1. USUARIOS
        GestorUsuarios gestorUsuarios = new GestorUsuarios();
        Administrador padre = new Administrador("Carlos García", "carlos@familia.com", "+57 300 000 0001");
        Consultor     hijo  = new Consultor("Sofía García", "sofia@familia.com", 17, 100_000);
        gestorUsuarios.registrar(padre);
        gestorUsuarios.registrar(hijo);

        System.out.println("\n--- Inicio de sesión ---");
        gestorUsuarios.iniciarSesion(padre.getId());
        gestorUsuarios.listarUsuarios();

        // 2. CATEGORÍAS
        GestorCategorias gestorCategorias = new GestorCategorias();
        gestorCategorias.listarCategorias();

        // 3. INGRESOS
        GestorIngresos gestorIngresos = new GestorIngresos();
        System.out.println("\n--- Registrando Ingresos ---");
        gestorIngresos.agregar(new Ingreso("Salario mensual Carlos", 5_000_000,
                LocalDate.of(2024, 3, 1), "Salario", Ingreso.FuenteIngreso.SALARIO, true));
        gestorIngresos.agregar(new Ingreso("Proyecto Freelance App", 1_200_000,
                LocalDate.of(2024, 3, 15), "Freelance", Ingreso.FuenteIngreso.FREELANCE, false));
        gestorIngresos.agregar(new Ingreso("Dividendos inversión", 350_000,
                LocalDate.of(2024, 3, 20), "Inversiones", Ingreso.FuenteIngreso.INVERSIONES, false));
        gestorIngresos.mostrarResumen();

        // 4. GASTOS
        double saldoInicial = gestorIngresos.calcularTotal();
        GestorGastos gestorGastos = new GestorGastos(saldoInicial);
        System.out.println("\n--- Registrando Gastos ---");

        Gasto mercado = new Gasto("Mercado semanal", 380_000,
                LocalDate.of(2024, 3, 5), "Alimentación", Gasto.PrioridadGasto.ESENCIAL);
        gestorGastos.agregar(mercado);

        Gasto servicios = new Gasto("Pago servicios hogar", 210_000,
                LocalDate.of(2024, 3, 6), "Servicios", Gasto.PrioridadGasto.ESENCIAL);
        gestorGastos.agregar(servicios);

        Gasto videojuego = new Gasto("Videojuego PS5", 320_000,
                LocalDate.of(2024, 3, 10), "Entretenimiento", Gasto.PrioridadGasto.OPCIONAL);
        if (gestorUsuarios.getSesionActual().puedeAprobarGasto()) {
            videojuego.aprobar(gestorUsuarios.getSesionActual().getNombre());
        }
        gestorGastos.agregar(videojuego);

        Gasto gastoGrande = new Gasto("Viaje internacional", 20_000_000,
                LocalDate.now(), "Otros", Gasto.PrioridadGasto.ESENCIAL);
        gestorGastos.agregar(gastoGrande); // Debe fallar por saldo insuficiente

        gestorGastos.mostrarResumen();

        // 5. REPORTES
        if (gestorUsuarios.getSesionActual().puedeVerReportes()) {
            ReporteFinanciero reporte = new ReporteFinanciero(
                    "Familia García", gestorIngresos, gestorGastos);
            reporte.mostrarReporteGeneral();
            reporte.mostrarReportePorCategorias();
            reporte.mostrarTopGastos(3);
            reporte.mostrarFlujoPorMes();
            reporte.mostrarEstadisticas();
        }

        // 6. CAMBIO DE SESIÓN A CONSULTOR
        System.out.println("\n--- Cambio de sesión ---");
        gestorUsuarios.cerrarSesion();
        gestorUsuarios.iniciarSesion(hijo.getId());
        Usuario sesionHijo = gestorUsuarios.getSesionActual();
        System.out.println("¿Puede aprobar gastos? " + (sesionHijo.puedeAprobarGasto() ? "Sí ✅" : "No ❌"));
        System.out.println("¿Puede ver reportes?   " + (sesionHijo.puedeVerReportes()  ? "Sí ✅" : "No ❌"));

        gestorUsuarios.cerrarSesion();
        System.out.println("\n✅ Sistema finalizado correctamente.");
    }
}