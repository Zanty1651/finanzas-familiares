package main.java.com.finanzas.modelo.roles;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class GestorUsuarios {

    private final List<Usuario> usuarios = new ArrayList<>();
    private Usuario sesionActual = null;

    public void registrar(Usuario usuario) {
        if (usuario == null) return;
        usuarios.add(usuario);
        System.out.printf("✅ Usuario registrado: %s (%s)%n", usuario.getNombre(), usuario.getRol());
    }

    public boolean iniciarSesion(String id) {
        Optional<Usuario> encontrado = usuarios.stream()
                .filter(u -> u.getId().equalsIgnoreCase(id) && u.isActivo())
                .findFirst();
        if (encontrado.isPresent()) {
            sesionActual = encontrado.get();
            System.out.println(sesionActual.getSaludo());
            return true;
        }
        System.out.println("❌ Usuario no encontrado o inactivo.");
        return false;
    }

    public void cerrarSesion() {
        if (sesionActual != null) {
            System.out.printf("👋 Sesión cerrada para: %s%n", sesionActual.getNombre());
            sesionActual = null;
        }
    }

    public Usuario getSesionActual() { return sesionActual; }
    public List<Usuario> obtenerTodos() { return new ArrayList<>(usuarios); }

    public List<Usuario> obtenerPorRol(Rol rol) {
        return usuarios.stream()
                .filter(u -> u.getRol() == rol)
                .collect(Collectors.toList());
    }

    public void listarUsuarios() {
        System.out.println("\n👥 ===== USUARIOS DEL SISTEMA =====");
        if (usuarios.isEmpty()) {
            System.out.println("   No hay usuarios registrados.");
            return;
        }
        usuarios.forEach(u -> System.out.println("   " + u));
        System.out.println("==================================");
    }
}