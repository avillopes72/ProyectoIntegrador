package com.comedor.vmce.modelo.clases;

import java.util.Objects;


public class Plato {

    private String codigo;
    private String nombre;
    private String descripcion;
    private double precio;
    private boolean habilitadoEnMenu;

    public Plato(String codigo, String nombre, String descripcion, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.habilitadoEnMenu = false;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public boolean isHabilitadoEnMenu() {
        return habilitadoEnMenu;
    }

    public void setHabilitadoEnMenu(boolean habilitadoEnMenu) {
        this.habilitadoEnMenu = habilitadoEnMenu;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Plato)) return false;
        Plato plato = (Plato) o;
        return Objects.equals(codigo, plato.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

    @Override
    public String toString() {
        return "[" + codigo + "] " + nombre + " - $" + String.format("%.2f", precio);
    }
}
