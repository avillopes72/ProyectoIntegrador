package com.comedor.vmce.modelo.daointerfaz;

import com.comedor.vmce.modelo.clases.Plato;
import javafx.collections.ObservableList;

import java.util.Optional;

public interface InterPlatoS {

    boolean agregarPlato(Plato plato);

    boolean actualizarPlato(String codigoOriginal, Plato platoActualizado);

    boolean eliminarPlato(Plato plato);

    Optional<Plato> buscarPorCodigo(String codigo);

    ObservableList<Plato> obtenerTodos();
}
