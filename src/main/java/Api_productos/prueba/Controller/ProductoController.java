package Api_productos.prueba.Controller;

import Api_productos.prueba.model.Producto;
import Api_productos.prueba.Service.productoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin("*")
public class ProductoController {

    private final productoService service;

    public ProductoController(productoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Producto> obtenerProductos() {
        return service.listarProductos();
    }
}
