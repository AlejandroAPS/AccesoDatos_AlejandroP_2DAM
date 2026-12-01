package es.calculoalquilerviviendas.model;

/**
 * Objeto que recibe los datos del formulario de alquiler.
 */
public class AlquilerForm {

    private Zona zona = Zona.FUENLABRADA;
    private Double superficie;
    private boolean familiaNumerosa;
    private boolean menorTreinta;
    private boolean discapacidad;

    public Zona getZona() {
        return zona;
    }

    public void setZona(Zona zona) {
        this.zona = zona;
    }

    public Double getSuperficie() {
        return superficie;
    }

    public void setSuperficie(Double superficie) {
        this.superficie = superficie;
    }

    public boolean isFamiliaNumerosa() {
        return familiaNumerosa;
    }

    public void setFamiliaNumerosa(boolean familiaNumerosa) {
        this.familiaNumerosa = familiaNumerosa;
    }

    public boolean isMenorTreinta() {
        return menorTreinta;
    }

    public void setMenorTreinta(boolean menorTreinta) {
        this.menorTreinta = menorTreinta;
    }

    public boolean isDiscapacidad() {
        return discapacidad;
    }

    public void setDiscapacidad(boolean discapacidad) {
        this.discapacidad = discapacidad;
    }
}
