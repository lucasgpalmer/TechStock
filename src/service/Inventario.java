package service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Predicate;
import model.Producto;

public class Inventario implements Crud<Producto, Integer>, Iterable<Producto> {

    private final List<Producto> lista = new ArrayList<>();

    // CRUD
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

    // ITERATOR
    @Override
    public Iterator<Producto> iterator() {
        return new IteradorInventario(lista);
    }

    // FUNCIONES
    public List<Producto> filtrar(Predicate<? super Producto> criterio) {
        Objects.requireNonNull(criterio, "El criterio de filtrado no puede ser null");
        List<Producto> productoFiltrados = new ArrayList<>();
        for (Producto p : lista) {
            if (criterio.test(p)) {
                productoFiltrados.add(p);
            }
        }
        return productoFiltrados;
    }

    public void crearTodos(Collection<? extends Producto> productos) {
        Objects.requireNonNull(productos);
        List<Producto> listaAuxiliar = new ArrayList<>(lista);
        for (Producto p : productos) {
            if (listaAuxiliar.contains(p)) {
                throw new IllegalArgumentException("Producto ya incluido");
            }
            listaAuxiliar.add(p);
        }
        lista.addAll(productos);
    }

    // MODIFICACION DE INVENTARIO
    public void modificarTodos(Consumer<? super Producto> modificacion, Predicate<? super Producto> validacion) {
        Objects.requireNonNull(validacion);
        Objects.requireNonNull(modificacion);
        for (Producto p : lista) {
            if (!validacion.test(p)) {
                throw new IllegalArgumentException("El producto " + p.getNombre() + " con id: " + p.getId() + ", no cumple con la validacion.");
            }
        }
        for (Producto p : lista) {
            modificacion.accept(p);
        }
    }

    public void modificarSi(Predicate<? super Producto> condicion, Consumer<? super Producto> modificacion, Predicate<? super Producto> validacion) {
        Objects.requireNonNull(condicion);
        Objects.requireNonNull(modificacion);
        Objects.requireNonNull(validacion);
        for (Producto p : lista) {
            if (condicion.test(p) && !validacion.test(p)) {
                throw new IllegalArgumentException("El producto " + p.getNombre() + " con id: " + p.getId() + ", no cumple con la validacion.");
            }
        }
        for (Producto p : lista) {
            if (condicion.test(p)) {
                modificacion.accept(p);
            }
        }
    }

}
