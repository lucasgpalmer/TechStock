package service;

import java.util.function.Consumer;

public interface Crud <T, ID> {
    
    T crear(T entidad);
    
    T leer(ID id);
    
    void actualizar(ID id, Consumer<? super T> modificacion);
    
    T eliminar(ID id);
    
}
