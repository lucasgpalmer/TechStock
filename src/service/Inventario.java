package service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Consumer;
import model.Producto;

public class Inventario implements Crud<Producto, Integer>, Iterable<Producto> {

    private final List<Producto> lista = new ArrayList<>();

    @Override
    public Producto crear(Producto entidad) {
        Objects.requireNonNull(entidad, "El producto no puede ser null");
        if (lista.contains(entidad)) {
            throw new IllegalArgumentException("Producto ya incluido");
        }
        lista.add(entidad);
        return entidad;
    }

    @Override
    public Producto leer(Integer id) {
        Objects.requireNonNull(id, "El ID no puede ser null");
        for (Producto p : lista) {
            if (p.getId() == id) {
                return p;
            }
        }
        throw new NoSuchElementException("No existe un producto con ID: " + id);
    }

    @Override
    public void actualizar(Integer id, Consumer<? super Producto> modificacion) {
        Objects.requireNonNull(id, "El ID no puede ser null");
        Objects.requireNonNull(modificacion, "La modificacion no puede ser null");
        for (Producto p : lista) {
            if (p.getId() == id) {
                modificacion.accept(p);
                return;
            }
        }
        throw new NoSuchElementException("No existe un producto con ID: " + id);
    }

    @Override
    public Producto eliminar(Integer id) { // repasar!!
        Objects.requireNonNull(id, "El ID no puede ser null");
        Iterator<Producto> iterator = lista.iterator();
        while (iterator.hasNext()) {
            Producto p = iterator.next();
            if (p.getId() == id) {
                iterator.remove();
                return p;
            }
        }
        throw new NoSuchElementException("No existe un producto con ID: " + id);
    }

    @Override
    public Iterator<Producto> iterator() {
        return new IteradorInventario(lista);
    }
}


