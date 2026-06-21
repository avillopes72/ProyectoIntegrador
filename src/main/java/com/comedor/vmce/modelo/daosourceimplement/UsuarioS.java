package com.comedor.vmce.modelo.daosourceimplement;

import com.comedor.vmce.modelo.clases.Usuario;
import com.comedor.vmce.modelo.daointerfaz.InterUsuarioS;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UsuarioS implements InterUsuarioS {

    private static UsuarioS instancia;
    private final List<Usuario> usuarios;

    private UsuarioS() {
        usuarios = new ArrayList<>();
        cargarUsuarioPorDefecto();
    }

    public static UsuarioS getInstancia() {
        if (instancia == null) {
            instancia = new UsuarioS();
        }
        return instancia;
    }

    /**
     * Usuario por defecto para poder ingresar al sistema la primera vez
     * sin necesidad de registrarse.
     * Usuario: admin / Cédula: 0000000000 / Contraseña: admin123
     */
    private void cargarUsuarioPorDefecto() {
        usuarios.add(new Usuario("admin", "0000000000", "admin123"));
        usuarios.add(new Usuario("kevin", "2200031207", "1234"));
        usuarios.add(new Usuario("jordan","123456789", "1234"));
    }

    @Override
    public boolean registrarUsuario(Usuario usuario) {
        if (existeUsuario(usuario.getNombreUsuario())) {
            return false;
        }
        usuarios.add(usuario);
        return true;
    }

    @Override
    public boolean existeUsuario(String nombreUsuario) {
        if (nombreUsuario == null) return false;
        return usuarios.stream()
                .anyMatch(u -> u.getNombreUsuario().equalsIgnoreCase(nombreUsuario.trim()));
    }

    @Override
    public Optional<Usuario> buscarPorNombreUsuario(String nombreUsuario) {
        if (nombreUsuario == null) return Optional.empty();
        return usuarios.stream()
                .filter(u -> u.getNombreUsuario().equalsIgnoreCase(nombreUsuario.trim()))
                .findFirst();
    }

    @Override
    public Optional<Usuario> validarCredenciales(String nombreUsuario, String contrasena) {
        return buscarPorNombreUsuario(nombreUsuario)
                .filter(u -> u.validarContrasena(contrasena));
    }

    @Override
    public List<Usuario> obtenerTodos() {
        return usuarios;
    }
}
