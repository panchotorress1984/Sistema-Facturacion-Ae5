package ec.uees.facturacion;

public class DetalleVenta {
    private final Producto producto;
    private final int cantidad;
    private final double precioUnitario;

    public DetalleVenta(Producto producto, int cantidad) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto es obligatorio");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = producto.obtenerPrecio();
    }

    public int getCantidad() { return cantidad; }
    public double calcularImporte() { return cantidad * precioUnitario; }
    public Producto getProducto() { return producto; }
}
