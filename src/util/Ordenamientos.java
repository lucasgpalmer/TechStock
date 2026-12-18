package util;

import java.util.Comparator;
import model.Producto;

public final class Ordenamientos {

    private Ordenamientos() {
    }

    public static final Comparator<Producto> POR_PRECIO = Comparator.comparingDouble(Producto::getPrecio);

    public static final Comparator<Producto> POR_PRECIO_DESC = Comparator.comparingDouble(Producto::getPrecio).reversed();

    public static final Comparator<Producto> POR_STOCK = Comparator.comparingInt(Producto::getStock);

    public static final Comparator<Producto> POR_STOCK_DESC = Comparator.comparingInt(Producto::getStock).reversed();

    public static final Comparator<Producto> POR_NOMBRE = Comparator.comparing(Producto::getNombre);

    public static final Comparator<Producto> POR_NOMBRE_DESC = Comparator.comparing(Producto::getNombre).reversed();

    public static final Comparator<Producto> POR_MARCA = Comparator.comparing(Producto::getMarca);

    public static final Comparator<Producto> POR_MARCA_DESC = Comparator.comparing(Producto::getMarca).reversed();

}
