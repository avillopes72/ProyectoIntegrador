package com.comedor.vmce.controladorvista;

import com.comedor.vmce.modelo.clases.Usuario;


public class SesionActual {

    private static Usuario usuarioActivo;

    private SesionActual() {
        // No se instancia
    }

    public static Usuario getUsuarioActivo() {
        return usuarioActivo;
    }

    public static void setUsuarioActivo(Usuario usuario) {
        usuarioActivo = usuario;
    }

    public static void cerrarSesion() {
        usuarioActivo = null;
    }
}
