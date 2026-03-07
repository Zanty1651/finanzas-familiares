package main.java.com.finanzas.modelo.roles;

public enum Rol {

    ADMINISTRADOR("Administrador", true, true, true, true),
    CONSULTOR("Consultor",         false, false, true, false),
    COLABORADOR("Colaborador",     true, false, true, false);

    private final String nombreMostrado;
    private final boolean puedeRegistrarGasto;
    private final boolean puedeAprobarGasto;
    private final boolean puedeVerReportes;
    private final boolean puedeGestionarUsuarios;

    Rol(String nombreMostrado, boolean puedeRegistrarGasto, boolean puedeAprobarGasto,
        boolean puedeVerReportes, boolean puedeGestionarUsuarios) {
        this.nombreMostrado = nombreMostrado;
        this.puedeRegistrarGasto = puedeRegistrarGasto;
        this.puedeAprobarGasto = puedeAprobarGasto;
        this.puedeVerReportes = puedeVerReportes;
        this.puedeGestionarUsuarios = puedeGestionarUsuarios;
    }

    public String getNombreMostrado() { return nombreMostrado; }
    public boolean isPuedeRegistrarGasto() { return puedeRegistrarGasto; }
    public boolean isPuedeAprobarGasto() { return puedeAprobarGasto; }
    public boolean isPuedeVerReportes() { return puedeVerReportes; }
    public boolean isPuedeGestionarUsuarios() { return puedeGestionarUsuarios; }

    @Override
    public String toString() { return nombreMostrado; }
}