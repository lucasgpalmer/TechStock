package model;

import java.util.Objects;

public abstract class Producto implements Comparable<Producto>{

    // CONTANTES STATICAS
    private static final int MAX_CHAR_NOMBRE = 50;
    private static final int MAX_CHAR_MARCA = 30;
    private static final int MAX_CHAR_DESCRIPCION = 250;

    // ATRIBUTOS
    private static int siguienteId = 1000;
    private final int id;
    private final String nombre;
    private final String descripcion;
    private final String marca;
    private int stock;
    private double precio;

    // CONSTRUCTOR
    public Producto(String nombre, String descripcion, String marca, int stock, double precio) {
        validarAtributos(nombre, descripcion, marca, stock, precio);
        this.id = siguienteId++;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.marca = marca;
        this.stock = stock;
        this.precio = precio;

    }

    // VALIDACIONES
    private static void validarAtributos(String nombre, String descripcion, String marca, int stock, double precio) {
        validarNombre(nombre);
        validarDescripcion(descripcion);
        validarMarca(marca);
        validarStock(stock);
        validarPrecio(precio);
    }

    protected static void validarTexto(String valor, String campo, int maxCaracteres) {
        if (valor == null || valor.isBlank() || valor.length() > maxCaracteres) {
            throw new IllegalArgumentException(campo + " debe tener entre 1 y " + maxCaracteres + " caracteres.");
        }
    }

    protected static void validarRango(int valor, int minimo, int maximo, String campo, String unidad) {
        if (valor < minimo || valor > maximo) {
            throw new IllegalArgumentException("El valor de " + campo + " debe estar entre " + minimo + " y " + maximo + " " + unidad + ".");
        }
    }

    private static void validarNombre(String nombre) {
        validarTexto(nombre, "Nombre", MAX_CHAR_NOMBRE);
    }

    private static void validarDescripcion(String descripcion) {
        validarTexto(descripcion, "Descripción", MAX_CHAR_DESCRIPCION);
    }

    private static void validarMarca(String marca) {
        validarTexto(marca, "Marca", MAX_CHAR_MARCA);
    }

    private static void validarStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
    }

    private static void validarPrecio(double precio) {
        if (!Double.isFinite(precio) || precio < 0) {
            throw new IllegalArgumentException("El precio debe ser un número finito y no negativo.");
        }
    }

    // COMPORTAMIENTO
    private void validarPositivo(int valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("El valor no puede ser negativo.");
        }
    }

    public void aumentarStock(int cantidad) {
        validarPositivo(cantidad);
        long nuevoStock = (long) stock + cantidad;
        if (nuevoStock > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Límite máximo de stock sobrepasado.");
        }
        stock = (int) nuevoStock;
    }

    public void reducirStock(int cantidad) {
        validarPositivo(cantidad);
        int nuevoStock = stock - cantidad;
        if (nuevoStock < 0) {
            throw new IllegalArgumentException("No hay stock suficiente.");
        }
        stock = nuevoStock;
    }

    public double calcularValorInventario() {
        return stock * precio; // posible error al infinito
    }

    public void actualizarPrecio(double nuevoPrecio) {
        validarPrecio(nuevoPrecio);
        precio = nuevoPrecio;
    }

    public boolean tieneStockDisponible() {
        return stock > 0;
    }

    private void validarPorcentaje(double porcentaje) {
        if (!Double.isFinite(porcentaje) || porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException("El porcentaje debe estar entre 0 y 100.");
        }
    }

    public void aplicarDescuento(double porcentaje) {
        validarPorcentaje(porcentaje);
        precio -= precio * porcentaje / 100;
    }

    // IGUALDAD
    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        return obj instanceof Producto p && id == p.id;
    }
    
    // GETTERS

    public int getId() {
        return id;
    }

    public double getPrecio() {
        return precio;
    }

    public String getNombre() {
        return nombre;
    }

    public String getMarca() {
        return marca;
    }

    public int getStock() {
        return stock;
    }        
    
    // ORDENAMIENTO
    @Override
    public int compareTo(Producto o) {
        Objects.requireNonNull(o, "El producto a comparar no puede ser null");
        return Integer.compare(id, o.id);
    }
    
    // ToString
    @Override
    public String toString() {
        return getClass().getSimpleName() + ": id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", marca=" + marca + ", stock=" + stock + ", precio=" + precio + ", ";
    }
    
    
    
   
    

}
