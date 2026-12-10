package ec.uees.facturacion;

import java.util.List;

public class ServicioVenta {
    private final RegistroComprobantes registro;

    public ServicioVenta(RegistroComprobantes registro) {
        this.registro = registro;
    }

    public Venta registrarVenta(List<Producto> productos, List<Integer> cantidades) {
        if (productos == null || cantidades == null || productos.isEmpty()
                || productos.size() != cantidades.size()) {
            throw new IllegalArgumentException("La venta debe tener productos y cantidades correspondientes");
        }

        Venta venta = new Venta();
        for (int i = 0; i < productos.size(); i++) {
            // DetalleVenta comprueba que cada cantidad sea mayor que cero.
            venta.agregarDetalle(productos.get(i), cantidades.get(i));
        }

        // La venta solo se guarda cuando todos sus detalles son válidos.
        registro.guardar(venta);
        return venta;
    }
}
