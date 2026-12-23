package model;

public class Tablet extends Producto implements Garantizable {

    // CONSTANTES ESTÁTICAS
    private static final int MAX_CHAR_SO = 30;
    private static final int MIN_RAM = 2;
    private static final int MAX_RAM = 24;
    private static final double MIN_PANTALLA = 7.0;
    private static final double MAX_PANTALLA = 18.0;
    private static final int MIN_ALMACENAMIENTO = 16;
    private static final int MAX_ALMACENAMIENTO = 2048;

    private static final int MESES_GARANTIA_BASE = 6;
    private static final int MESES_GARANTIA_ADICIONALES = 6;
    private static final double PULGADAS_MINIMA_GARANTIA = 12.0;

    // ATRIBUTOS
    private final String sistemaOperativo;
    private final int ram;
    private final double tamanioPantalla;
    private final int almacenamiento;
    private final boolean tieneLapiz;

    // CONSTRUCTORES
    public Tablet(String nombre, String descripcion, String marca, int stock, double precio, String sistemaOperativo, int ram, double tamanioPantalla, int almacenamiento, boolean tieneLapiz) {
        super(nombre, descripcion, marca, stock, precio);
        validarAtributosTablet(sistemaOperativo, ram, tamanioPantalla, almacenamiento);
        this.sistemaOperativo = sistemaOperativo;
        this.ram = ram;
        this.tamanioPantalla = tamanioPantalla;
        this.almacenamiento = almacenamiento;
        this.tieneLapiz = tieneLapiz;
    }

    public Tablet(String nombre, String descripcion, String marca, int stock, double precio, String sistemaOperativo, int ram, double tamanioPantalla, int almacenamiento) {
        this(nombre, descripcion, marca, stock, precio, sistemaOperativo, ram, tamanioPantalla, almacenamiento, false);
    }

    // VALIDACIONES
    private static void validarAtributosTablet(String so, int ram, double tamanioPantalla, int almacenamiento) {
        validarSistemaOperativo(so);
        validarRAM(ram);
        validarTamanio(tamanioPantalla);
        validarAlmacenamiento(almacenamiento);
    }

    private static void validarSistemaOperativo(String so) {
        validarTexto(so, "Sistema Operativo", MAX_CHAR_SO);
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
        validarRango(almacenamiento, MIN_ALMACENAMIENTO, MAX_ALMACENAMIENTO, "Almacenamiento", "GB");
    }

    @Override
    public int obtenerMesesGarantia() {
        return calcularGarantia(MESES_GARANTIA_BASE, MESES_GARANTIA_ADICIONALES, tamanioPantalla >= PULGADAS_MINIMA_GARANTIA);
    }

    // ToString

    @Override
    public String toString() {
        return super.toString() + "sistemaOperativo=" + sistemaOperativo + ", ram=" + ram + ", tamanioPantalla=" + tamanioPantalla + ", almacenamiento=" + almacenamiento + ", tieneLapiz=" + tieneLapiz + '.';
    }
    
    
    
}
