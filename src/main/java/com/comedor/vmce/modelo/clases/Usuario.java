package com.comedor.vmce.modelo.clases;


public class Usuario {

    private String nombreUsuario; // credencial única (login)
    private String cedula;        // cédula / identificación
    private String contrasena;

    public Usuario(String nombreUsuario, String cedula, String contrasena) {
        this.nombreUsuario = nombreUsuario;
        this.cedula = cedula;
        this.contrasena = contrasena;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public boolean validarContrasena(String contrasenaIngresada) {
        return this.contrasena != null && this.contrasena.equals(contrasenaIngresada);
    }

    @Override
    public String toString() {
        return nombreUsuario + " (C.I. " + cedula + ")";
    }
}
