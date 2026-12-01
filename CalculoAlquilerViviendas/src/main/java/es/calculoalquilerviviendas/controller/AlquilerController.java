package es.calculoalquilerviviendas.controller;

import es.calculoalquilerviviendas.model.AlquilerForm;
import es.calculoalquilerviviendas.model.Zona;
import es.calculoalquilerviviendas.service.AlquilerService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AlquilerController {

    private final AlquilerService alquilerService;

    public AlquilerController(AlquilerService alquilerService) {
        this.alquilerService = alquilerService;
    }

    /**
     * Muestra el formulario y el historial de alquileres de la sesión.
     */
    @GetMapping("/")
    public String index(Model model) {
        prepararModelo(model);
        return "index";
    }

    /**
     * Procesa el formulario, calcula el alquiler y redirige a la página principal.
     */
    @PostMapping("/calcular")
    public String calcular(@ModelAttribute("alquilerForm") AlquilerForm form,
                           BindingResult result,
                           Model model) {

        if (form.getSuperficie() == null) {
            result.rejectValue("superficie", "superficie.requerida",
                    "La superficie es obligatoria");
        } else if (form.getSuperficie() <= 0) {
            result.rejectValue("superficie", "superficie.positiva",
                    "La superficie debe ser un valor positivo");
        }

        if (result.hasErrors()) {
            prepararModelo(model);
            return "index";
        }

        alquilerService.calcular(form);
        return "redirect:/";
    }

    /**
     * Invalida la sesión (y con ella el historial) y vuelve a la página principal.
     */
    @PostMapping("/cerrar-sesion")
    public String cerrarSesion(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    private void prepararModelo(Model model) {
        if (!model.containsAttribute("alquilerForm")) {
            model.addAttribute("alquilerForm", new AlquilerForm());
        }
        model.addAttribute("zonas", Zona.values());
        model.addAttribute("historial", alquilerService.getHistorial());
    }
}
