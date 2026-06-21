package com.comedor.vmce.modelo.daointerfaz;

import com.comedor.vmce.modelo.clases.Usuario;

import java.util.List;
import java.util.Optional;

/**
 * Paquete: Modelo / DaoInterfaz
 * Contrato de acceso a datos para Usuario. La implementación real
 * (en memoria) está en DaoSourceImplement.UsuarioS.
 */
public interface InterUsuarioS {

    boolean registrarUsuario(Usuario usuario);

    boolean existeUsuario(String nombreUsuario);

    Optional<Usuario> buscarPorNombreUsuario(String nombreUsuario);

    Optional<Usuario> validarCredenciales(String nombreUsuario, String contrasena);

    List<Usuario> obtenerTodos();
}
