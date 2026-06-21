package com.comedor.vmce.modelo.daointerfaz;

import com.comedor.vmce.modelo.clases.Plato;
import javafx.collections.ObservableList;


public interface InterMenuS {

    void agregarAlMenu(Plato plato);

    void quitarDelMenu(Plato plato);

    ObservableList<Plato> obtenerPlatosEnMenu();
}
