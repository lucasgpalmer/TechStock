package model;

import java.util.Objects;

public class Notebook extends Producto implements Garantizable {

    // CONTANTES STATICAS
    private static final int MAX_CHAR_PROCESADOR = 60;
    private static final int MIN_RAM = 4;
    private static final int MAX_RAM = 128;
    private static final double MIN_PANTALLA = 10.0;
    private static final double MAX_PANTALLA = 18.0;
    private static final int MIN_ALMACENAMIENTO = 64;
    private static final int MAX_ALMACENAMIENTO = 8192;

    private static final int MESES_GARANTIA_BASE = 12;
    private static final int MESES_GARANTIA_ADICIONALES = 6;
    private static final int RAM_MINIMA_GARANTIA = 32;

    // ATRIBUTOS
    private final String procesador;
    private final int ram;
    private final TipoRAM tipoRAM;
    private final double tamanioPantalla;
    private final int almacenamiento;

    // CONSTRUCTOR
    public Notebook(String nombre, String descripcion, String marca, int stock, double precio, String procesador, int ram, TipoRAM tipoRAM, double tamanioPantalla, int almacenamiento) {
        super(nombre, descripcion, marca, stock, precio);
        validarAtributosNotebook(procesador, ram, tipoRAM, tamanioPantalla, almacenamiento);
        this.procesador = procesador;
        this.ram = ram;
        this.tipoRAM = tipoRAM;
        this.tamanioPantalla = tamanioPantalla;
        this.almacenamiento = almacenamiento;
    }

    // VALIDACIONES
    private static void validarAtributosNotebook(String procesador, int ram, TipoRAM tipoRAM, double tamanioPantalla, int almacenamiento) {
        validarProcesador(procesador);
        validarRAM(ram);
        Objects.requireNonNull(tipoRAM);
        validarTamanio(tamanioPantalla);
        validarAlmacenamiento(almacenamiento);
    }

    private static void validarProcesador(String procesador) {
        validarTexto(procesador, "Procesador", MAX_CHAR_PROCESADOR);
    }

    private static void validarRAM(int ram) {
        validarRango(ram, MIN_RAM, MAX_RAM, "RAM", "GB");
    }

    private static void validarTamanio(double tamanioPantalla) {
        if (!Double.isFinite(tamanioPantalla) || tamanioPantalla < MIN_PANTALLA || tamanioPantalla > MAX_PANTALLA) {
            throw new IllegalArgumentException("El tamaño de pantalla debe estar entre " + MIN_PANTALLA + " y " + MAX_PANTALLA + " pulgadas.");
        }
    }

    private static void validarAlmacenamiento(int almacenamiento) {
        validarRango(almacenamiento, MIN_ALMACENAMIENTO, MAX_ALMACENAMIENTO, "almacenamiento", "GB");
    }

    @Override
    public int obtenerMesesGarantia() {
        return calcularGarantia(MESES_GARANTIA_BASE, MESES_GARANTIA_ADICIONALES, ram >= RAM_MINIMA_GARANTIA);
    }

    // ToString
    @Override
    public String toString() {
        return super.toString() + "procesador=" + procesador + ", ram=" + ram + ", tipoRAM=" + tipoRAM + ", tamanioPantalla=" + tamanioPantalla + ", almacenamiento=" + almacenamiento + '.';
    }
    
    
    
}
