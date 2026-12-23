package model;

public class Celular extends Producto implements Garantizable {

    // CONSTANTES ESTÁTICAS
    private static final int MAX_CHAR_SO = 30;
    private static final int MIN_RAM = 2;
    private static final int MAX_RAM = 24;
    private static final int MIN_ALMACENAMIENTO = 16;
    private static final int MAX_ALMACENAMIENTO = 2048;
    private static final int MIN_CAMARA = 2;
    private static final int MAX_CAMARA = 200;
    private static final int MIN_BATERIA = 1000;
    private static final int MAX_BATERIA = 10000;

    private static final int MESES_GARANTIA_BASE = 12;
    private static final int MESES_GARANTIA_ADICIONALES = 6;
    private static final int ALMACENAMIENTO_MINIMO_GARANTIA = 512;

    // ATRIBUTOS
    private final String sistemaOperativo;
    private final int ram;
    private final int almacenamiento;
    private final int camaraPrincipal;
    private final int bateria;

    // CONSTRUCTOR
    public Celular(String nombre, String descripcion, String marca, int stock, double precio, String sistemaOperativo, int ram, int almacenamiento, int camaraPrincipal, int bateria) {
        super(nombre, descripcion, marca, stock, precio);
        validarAtributosCelular(sistemaOperativo, ram, almacenamiento, camaraPrincipal, bateria);
        this.sistemaOperativo = sistemaOperativo;
        this.ram = ram;
        this.almacenamiento = almacenamiento;
        this.camaraPrincipal = camaraPrincipal;
        this.bateria = bateria;
    }

    // VALIDACIONES
    private static void validarAtributosCelular(String so, int ram, int almacenamiento, int camaraPrincipal, int bateria) {
        validarSistemaOperativo(so);
        validarRAM(ram);
        validarAlmacenamiento(almacenamiento);
        validarCamara(camaraPrincipal);
        validarBateria(bateria);
    }

    private static void validarSistemaOperativo(String so) {
        validarTexto(so, "Sistema Operativo", MAX_CHAR_SO);
    }

    private static void validarRAM(int ram) {
        validarRango(ram, MIN_RAM, MAX_RAM, "RAM", "GB");
    }

    private static void validarAlmacenamiento(int almacenamiento) {
        validarRango(almacenamiento, MIN_ALMACENAMIENTO, MAX_ALMACENAMIENTO, "Almacenamiento", "GB");
    }

    private static void validarCamara(int camara) {
        validarRango(camara, MIN_CAMARA, MAX_CAMARA, "Cámara Principal", "MP");
    }

    private static void validarBateria(int bateria) {
        validarRango(bateria, MIN_BATERIA, MAX_BATERIA, "Batería", "mAh");
    }

    @Override
    public int obtenerMesesGarantia() {
        return calcularGarantia(MESES_GARANTIA_BASE, MESES_GARANTIA_ADICIONALES, almacenamiento >= ALMACENAMIENTO_MINIMO_GARANTIA);
    }

    // ToString
    @Override
    public String toString() {
        return super.toString() + "sistemaOperativo=" + sistemaOperativo + ", ram=" + ram + ", almacenamiento=" + almacenamiento + ", camaraPrincipal=" + camaraPrincipal + ", bateria=" + bateria + '.';
    }
    
    
    
    
}
