
package unida.producto;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService {
    private List<Producto> lista = new ArrayList<>();
    public List<Producto> obtenerTodos() { return lista; }
    public Producto guardar(Producto p) { lista.add(p); return p; }
}
