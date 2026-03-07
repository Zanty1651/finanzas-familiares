package main.java.com.finanzas.modelo.roles;

import java.util.UUID;

public abstract class Usuario {

    private final String id;
    private String nombre;
    private String email;
    private final Rol rol;
    private boolean activo;

    public Usuario(String nombre, String email, Rol rol) {
        this.id = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        this.nombre = nombre;
        this.email = email;
        this.rol = rol;
        this.activo = true;
    }

    public boolean puedeRegistrarGasto()    { return rol.isPuedeRegistrarGasto(); }
    public boolean puedeAprobarGasto()      { return rol.isPuedeAprobarGasto(); }
    public boolean puedeVerReportes()       { return rol.isPuedeVerReportes(); }
    public boolean puedeGestionarUsuarios() { return rol.isPuedeGestionarUsuarios(); }

    public abstract String getSaludo();

    public String getId()    { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Rol getRol()      { return rol; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    @Override
    public String toString() {
        return String.format("Usuario[ID:%s | %s | Rol: %-15s | Email: %-25s | Activo: %s]",
                id, nombre, rol.getNombreMostrado(), email, activo ? "✅" : "❌");
    }
}