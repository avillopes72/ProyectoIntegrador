package com.comedor.vmce.modelo.daosourceimplement;

import com.comedor.vmce.modelo.clases.Menu;
import com.comedor.vmce.modelo.clases.Plato;
import com.comedor.vmce.modelo.daointerfaz.InterMenuS;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.List;

public class MenuS implements InterMenuS {

    private static MenuS instancia;

    private final List<Menu> menus;             // entidades Menu (relación con el diagrama)
    private final ObservableList<Plato> platosEnMenu; // vista práctica para la UI

    private MenuS() {
        menus = new ArrayList<>();
        platosEnMenu = FXCollections.observableArrayList();
        cargarMenuDeEjemplo();
    }

    private void cargarMenuDeEjemplo() {
        PlatoS platoS = PlatoS.getInstancia();
        for (Plato plato : platoS.obtenerTodos()) {
            agregarAlMenu(plato); // reutiliza el método que ya marca habilitadoEnMenu = true
        }
    }

    public static MenuS getInstancia() {
        if (instancia == null) {
            instancia = new MenuS();
        }
        return instancia;
    }

    @Override
    public void agregarAlMenu(Plato plato) {
        plato.setHabilitadoEnMenu(true);
        boolean yaExiste = menus.stream().anyMatch(m -> m.getCodigoPlato().equals(plato.getCodigo()));
        if (!yaExiste) {
            menus.add(new Menu(plato));
            platosEnMenu.add(plato);

        }
    }

    @Override
    public void quitarDelMenu(Plato plato) {
        plato.setHabilitadoEnMenu(false);
        menus.removeIf(m -> m.getCodigoPlato().equals(plato.getCodigo()));
        platosEnMenu.remove(plato);
    }

    @Override
    public ObservableList<Plato> obtenerPlatosEnMenu() {
        return platosEnMenu;
    }

}
