package es.calculoalquilerviviendas.service;

import es.calculoalquilerviviendas.model.Alquiler;
import es.calculoalquilerviviendas.model.AlquilerForm;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.List;

/**
 * Servicio con ámbito de sesión que calcula el alquiler y conserva
 * el historial de cálculos realizados por el usuario.
 */
@Service
@SessionScope
public class AlquilerService {

    private static final int DESCUENTO_MAXIMO = 30;

    private final List<Alquiler> historial = new ArrayList<>();

    /**
     * Calcula el alquiler a partir de los datos del formulario y lo añade al historial.
     */
    public Alquiler calcular(AlquilerForm form) {
        double precioBase = redondear(form.getSuperficie() * form.getZona().getPrecioMetroCuadrado());

        int descuento = 0;
        if (form.isFamiliaNumerosa()) {
            descuento += 10;
        }
        if (form.isMenorTreinta()) {
            descuento += 5;
        }
        if (form.isDiscapacidad()) {
            descuento += 15;
        }
        descuento = Math.min(descuento, DESCUENTO_MAXIMO);

        double precioFinal = redondear(precioBase * (1 - descuento / 100.0));

        Alquiler alquiler = new Alquiler(
                form.getZona(),
                form.getSuperficie(),
                precioBase,
                descuento,
                precioFinal
        );
        historial.add(alquiler);
        return alquiler;
    }

    /**
     * Devuelve una copia del historial para que la vista no pueda modificarlo.
     */
    public List<Alquiler> getHistorial() {
        return List.copyOf(historial);
    }

    private double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
