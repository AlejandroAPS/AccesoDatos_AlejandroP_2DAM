package es.calculoalquilerviviendas.model;

/**
 * Resultado de un cálculo de alquiler almacenado en el historial de la sesión.
 */
public class Alquiler {

    private final Zona zona;
    private final double superficie;
    private final double precioBase;
    private final int porcentajeDescuento;
    private final double precioFinal;

    public Alquiler(Zona zona, double superficie, double precioBase,
                    int porcentajeDescuento, double precioFinal) {
        this.zona = zona;
        this.superficie = superficie;
        this.precioBase = precioBase;
        this.porcentajeDescuento = porcentajeDescuento;
        this.precioFinal = precioFinal;
    }

    public Zona getZona() {
        return zona;
    }

    public double getSuperficie() {
        return superficie;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public int getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

    public double getPrecioFinal() {
        return precioFinal;
    }
}
