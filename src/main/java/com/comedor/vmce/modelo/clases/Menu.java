package com.comedor.vmce.modelo.clases;


public class Menu {

    private String codigoPlato; // referencia al código del Plato mostrado
    private Plato plato;

    public Menu(Plato plato) {
        this.plato = plato;
        this.codigoPlato = plato.getCodigo();
    }

    public String getCodigoPlato() {
        return codigoPlato;
    }

    public void setCodigoPlato(String codigoPlato) {
        this.codigoPlato = codigoPlato;
    }

    public Plato getPlato() {
        return plato;
    }

    public void setPlato(Plato plato) {
        this.plato = plato;
        this.codigoPlato = plato.getCodigo();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Menu)) return false;
        Menu menu = (Menu) o;
        return codigoPlato != null && codigoPlato.equals(menu.codigoPlato);
    }

    @Override
    public int hashCode() {
        return codigoPlato != null ? codigoPlato.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "Menu[" + codigoPlato + "]";
    }
}
