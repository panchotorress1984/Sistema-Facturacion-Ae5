package ec.uees.facturacion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RegistroComprobantes {
    private final List<Venta> ventas = new ArrayList<>();

    public void guardar(Venta venta) {
        ventas.add(venta);
    }

    public int cantidadRegistrada() {
        return ventas.size();
    }

    public List<Venta> obtenerVentas() {
        return Collections.unmodifiableList(ventas);
    }
}
