package com.comedor.vmce.controladormodelo;

import com.comedor.vmce.modelo.clases.Plato;
import com.comedor.vmce.modelo.daointerfaz.InterMenuS;
import com.comedor.vmce.modelo.daosourceimplement.MenuS;
import javafx.collections.ObservableList;

public class ControlMenuM {

    private final InterMenuS menuDao;

    public ControlMenuM() {
        this.menuDao = MenuS.getInstancia();
    }

    public ObservableList<Plato> obtenerPlatosEnMenu() {
        return menuDao.obtenerPlatosEnMenu();
    }

    /*
     Agrega un plato al menú público.
     @return null si todo fue bien, o un mensaje de error/aviso.
     */
    public String agregarAlMenu(Plato plato) {
        if (plato == null) {
            return "Seleccione un plato para agregarlo al menú.";
        }
        if (plato.isHabilitadoEnMenu()) {
            return "Ese plato ya está en el menú público.";
        }
        menuDao.agregarAlMenu(plato);
               
        return null;
    }

    /**
     * Quita un plato del menú público (no lo elimina del sistema).
     * @return null si todo fue bien, o un mensaje de error/aviso.
     */
    public String quitarDelMenu(Plato plato) {
        if (plato == null) {
            return "Seleccione un plato del menú para quitarlo.";
        }
        menuDao.quitarDelMenu(plato);
        return null;
    }
}
