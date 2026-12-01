package es.calculoalquilerviviendas.model;

/**
 * Zonas disponibles para el cálculo del alquiler y su precio por metro cuadrado.
 */
public enum Zona {

    LEGANES("Leganés", 10.0),
    FUENLABRADA("Fuenlabrada", 8.0),
    GETAFE("Getafe", 12.0),
    MOSTOLES("Móstoles", 7.0);

    private final String nombre;
    private final double precioMetroCuadrado;

    Zona(String nombre, double precioMetroCuadrado) {
        this.nombre = nombre;
        this.precioMetroCuadrado = precioMetroCuadrado;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecioMetroCuadrado() {
        return precioMetroCuadrado;
    }
}
