package ec.uees.facturacion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Venta {
    private final List<DetalleVenta> detalles = new ArrayList<>();

    public void agregarDetalle(Producto producto, int cantidad) {
        detalles.add(new DetalleVenta(producto, cantidad));
    }

    public List<DetalleVenta> getDetalles() {
        return Collections.unmodifiableList(detalles);
    }

    public double calcularSubtotal() {
        return detalles.stream().mapToDouble(DetalleVenta::calcularImporte).sum();
    }
}
