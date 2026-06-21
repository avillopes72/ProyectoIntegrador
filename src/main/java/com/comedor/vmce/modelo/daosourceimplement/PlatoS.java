package com.comedor.vmce.modelo.daosourceimplement;

import com.comedor.vmce.modelo.clases.Plato;
import com.comedor.vmce.modelo.daointerfaz.InterPlatoS;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.Optional;


public class PlatoS implements InterPlatoS {

    private static PlatoS instancia;
    private final ObservableList<Plato> platos;

    private PlatoS() {
        platos = FXCollections.observableArrayList();
        cargarPlatosDeEjemplo();
        
    }

    public static PlatoS getInstancia() {
        if (instancia == null) {
            instancia = new PlatoS();
        }
        return instancia;
    }

    private void cargarPlatosDeEjemplo() {
        platos.add(new Plato("P001", "Bandeja Paisa", "Frijoles, arroz, carne, chicharrón, huevo y arepa", 12.50));
        platos.add(new Plato("P002", "Sopa de Verduras", "Sopa casera con vegetales frescos de la temporada", 5.00));
        platos.add(new Plato("P003", "Jugo Natural", "Jugo de fruta natural del día", 2.00));
        platos.add(new Plato("P004", "Ceviche Mixto", "Camarón y pescado, limón, cilantro, tomate, chifle", 7.50));
        platos.add(new Plato("P005", "Papas Rústicas", "Papas al horno con piel, alioli y hierbas", 3.00));
        platos.add(new Plato("P006", "Cerveza Artesanal", "IPA local, amargor equilibrado, 500ml", 6.00));
    }

    @Override
    public boolean agregarPlato(Plato plato) {
        if (buscarPorCodigo(plato.getCodigo()).isPresent()) {
            return false;
        }
        platos.add(plato);
        return true;
    }

    @Override
    public boolean actualizarPlato(String codigoOriginal, Plato platoActualizado) {
        Optional<Plato> existente = buscarPorCodigo(codigoOriginal);
        if (existente.isEmpty()) {
            return false;
        }
        Plato plato = existente.get();
        plato.setCodigo(platoActualizado.getCodigo());
        plato.setNombre(platoActualizado.getNombre());
        plato.setDescripcion(platoActualizado.getDescripcion());
        plato.setPrecio(platoActualizado.getPrecio());
        return true;
    }

    @Override
    public boolean eliminarPlato(Plato plato) {
        return platos.remove(plato);
    }

    @Override
    public Optional<Plato> buscarPorCodigo(String codigo) {
        return platos.stream()
                .filter(p -> p.getCodigo().equalsIgnoreCase(codigo))
                .findFirst();
    }

    @Override
    public ObservableList<Plato> obtenerTodos() {
        return platos;
    }
}
