package es.modeloejemplo.controlador;


import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.annotation.SessionScope;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;

public class controlador {
    @RequestMapping("/prueba1")
    public String peticionPrueba1(Model model) {
        model.addAttribute("mensaje", "Hola Mundo desde /prueba1");
        return "ejemplo1";
    }

    @RequestMapping("/")
    public ModelAndView peticionRaiz() {
        ModelAndView mv = new ModelAndView();
        mv.addObject("mensaje", "Hola Mundo desde home page");
        mv.setViewName("index");
        return mv;
    }

    @RequestMapping("/prueba2")
    public String peticion2() {
        return "ejemplo2";
    }

    @RequestMapping("/volver")
    public String peticionVolver() {
        return "redirect:/";
    }

    @Service
    @SessionScope
    public class Carrito {
        private ArrayList<producto> productos;


        public Carrito() {
            this.productos = new ArrayList<producto>();
        }


        public ArrayList<producto> getProductos() {
            return productos;
        }
    }

}
