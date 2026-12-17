package model;

public interface Garantizable {

    int obtenerMesesGarantia();

    default int calcularGarantia(int mesesBase, int mesesAdicionales, boolean cumpleCondicion) {
        return cumpleCondicion ? mesesBase + mesesAdicionales : mesesBase;
    }

}
