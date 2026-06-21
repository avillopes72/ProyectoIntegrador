package com.comedor.vmce.controladormodelo;

import com.comedor.vmce.modelo.clases.Usuario;
import com.comedor.vmce.modelo.daointerfaz.InterUsuarioS;
import com.comedor.vmce.modelo.daosourceimplement.UsuarioS;

import java.util.Optional;

public class ControlUsuarioM {

    private final InterUsuarioS usuarioDao;

    public ControlUsuarioM() {
        this.usuarioDao = UsuarioS.getInstancia();
    }

    /**
     * Intenta iniciar sesión. Devuelve el Usuario si las credenciales
     * son correctas, o Optional.empty() si no.
     */
    public Optional<Usuario> iniciarSesion(String nombreUsuario, String contrasena) {
        return usuarioDao.validarCredenciales(nombreUsuario, contrasena);
    }

    public boolean existeUsuario(String nombreUsuario) {
        return usuarioDao.existeUsuario(nombreUsuario);
    }

    /**
     * Registra un nuevo usuario aplicando las reglas de negocio básicas:
     * campos no vacíos, contraseñas coincidentes, longitud mínima y
     * nombre de usuario único.
     */
    public String registrarUsuario(String nombreUsuario, String cedula, String contrasena, String confirmar) {
        if (nombreUsuario == null || nombreUsuario.isBlank()
                || cedula == null || cedula.isBlank()
                || contrasena == null || contrasena.isBlank()) {
            return "Todos los campos son obligatorios.";
        }
        if (!contrasena.equals(confirmar)) {
            return "Las contraseñas no coinciden.";
        }
        if (contrasena.length() < 4) {
            return "La contraseña debe tener al menos 4 caracteres.";
        }
        if (usuarioDao.existeUsuario(nombreUsuario)) {
            return "Ese nombre de usuario ya está en uso.";
        }

        Usuario nuevo = new Usuario(nombreUsuario.trim(), cedula.trim(), contrasena.trim());
        usuarioDao.registrarUsuario(nuevo);
        return null; // null significa "sin errores"
    }
}
