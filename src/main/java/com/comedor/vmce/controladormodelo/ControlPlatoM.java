package com.comedor.vmce.controladormodelo;

import com.comedor.vmce.modelo.clases.Plato;
import com.comedor.vmce.modelo.daointerfaz.InterPlatoS;
import com.comedor.vmce.modelo.daosourceimplement.PlatoS;
import javafx.collections.ObservableList;

import java.util.Optional;


public class ControlPlatoM {

    private final InterPlatoS platoDao;

    public ControlPlatoM() {
        this.platoDao = PlatoS.getInstancia();
    }

    public ObservableList<Plato> obtenerTodos() {
        return platoDao.obtenerTodos();
    }

    public Optional<Plato> buscarPorCodigo(String codigo) {
        return platoDao.buscarPorCodigo(codigo);
    }

    /**
     * Crea un nuevo plato validando código único, campos obligatorios
     * y precio numérico no negativo.
     * @return null si todo fue bien, o un mensaje de error.
     */
    public String crearPlato(String codigo, String nombre, String descripcion, String precioTexto) {
        String error = validarCampos(codigo, nombre, descripcion, precioTexto);
        if (error != null) return error;

        if (platoDao.buscarPorCodigo(codigo).isPresent()) {
            return "Ya existe un plato con ese código.";
        }

        double precio = Double.parseDouble(precioTexto.replace(",", "."));
        platoDao.agregarPlato(new Plato(codigo.trim(), nombre.trim(), descripcion.trim(), precio));
        return null;
    }

    /**
     * Edita un plato existente identificado por su código original.
     * @return null si todo fue bien, o un mensaje de error.
     */
    public String editarPlato(String codigoOriginal, String codigo, String nombre, String descripcion, String precioTexto) {
        String error = validarCampos(codigo, nombre, descripcion, precioTexto);
        if (error != null) return error;

        if (!codigoOriginal.equalsIgnoreCase(codigo) && platoDao.buscarPorCodigo(codigo).isPresent()) {
            return "Ya existe otro plato con ese código.";
        }

        double precio = Double.parseDouble(precioTexto.replace(",", "."));
        Plato actualizado = new Plato(codigo.trim(), nombre.trim(), descripcion.trim(), precio);
        platoDao.actualizarPlato(codigoOriginal, actualizado);
        return null;
    }

    public boolean eliminarPlato(Plato plato) {
        return platoDao.eliminarPlato(plato);
    }

    private String validarCampos(String codigo, String nombre, String descripcion, String precioTexto) {
        if (esVacio(codigo) || esVacio(nombre) || esVacio(descripcion) || esVacio(precioTexto)) {
            return "Todos los campos son obligatorios.";
        }
        try {
            double precio = Double.parseDouble(precioTexto.replace(",", "."));
            if (precio < 0) {
                return "El precio no puede ser negativo.";
            }
        } catch (NumberFormatException e) {
            return "El precio debe ser un número válido. Ej: 8.50";
        }
        return null;
    }

    private boolean esVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }
}
