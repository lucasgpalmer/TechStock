package service;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import model.Producto;

public class IteradorInventario implements Iterator<Producto>{
    
    private int posicionActual = 0;
    private final List<Producto> lista;

    public IteradorInventario(List<Producto> lista) {
        this.lista = Objects.requireNonNull(lista);
    }
    
    @Override
    public boolean hasNext() {
        return posicionActual < lista.size();
    }

    @Override
    public Producto next() {
        if(!hasNext()){
            throw new NoSuchElementException();
        }
        return lista.get(posicionActual++);
    }
    
}
