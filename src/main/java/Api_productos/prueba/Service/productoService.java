package Api_productos.prueba.Service;

import Api_productos.prueba.model.Producto;
import Api_productos.prueba.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class productoService {

    private final ProductoRepository repository;

    public productoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> listarProductos() {
        return repository.findAll();
    }
}
