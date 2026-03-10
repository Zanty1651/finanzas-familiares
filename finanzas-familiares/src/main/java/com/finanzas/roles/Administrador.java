package com.finanzas.roles;

public class Administrador extends Usuario {

    private String telefono;

    public Administrador(String nombre, String email, String telefono) {
        super(nombre, email, Rol.ADMINISTRADOR);
        this.telefono = telefono;
    }

    @Override
    public String getSaludo() {
        return String.format("👑 Bienvenido/a, Administrador %s. Tienes acceso completo al sistema.",
                getNombre());
    }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
}