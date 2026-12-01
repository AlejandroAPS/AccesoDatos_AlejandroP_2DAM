package es.modeloejemplo.modelos;
import es.modeloejemplo.controlador.producto;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;


import java.util.ArrayList;


@Service
@SessionScope
public class carrito {
    private ArrayList<producto> productos;


    public carrito() {
        this.productos = new ArrayList<producto>();
    }


    public ArrayList<producto> getProductos() {
        return productos;
    }
}
