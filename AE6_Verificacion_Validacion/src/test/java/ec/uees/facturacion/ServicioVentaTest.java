package ec.uees.facturacion;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class ServicioVentaTest {

    @Test
    void registrarVentaConCantidadValidaDebeGuardarLaVenta() {
        RegistroComprobantes registro = new RegistroComprobantes();
        ServicioVenta servicio = new ServicioVenta(registro);
        Producto producto = new Producto("P01", "Cuaderno", 2.50);

        Venta venta = servicio.registrarVenta(List.of(producto), List.of(2));

        assertEquals(1, registro.cantidadRegistrada());
        assertEquals(5.00, venta.calcularSubtotal(), 0.001);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -3})
    void cantidadCeroONegativaDebeRechazarseSinGuardar(int cantidad) {
        RegistroComprobantes registro = new RegistroComprobantes();
        ServicioVenta servicio = new ServicioVenta(registro);
        Producto producto = new Producto("P01", "Cuaderno", 2.50);

        assertThrows(IllegalArgumentException.class,
                () -> servicio.registrarVenta(List.of(producto), List.of(cantidad)));

        assertEquals(0, registro.cantidadRegistrada());
    }

    @Test
    void cantidadMinimaValidaUnoDebePermitirRegistrar() {
        RegistroComprobantes registro = new RegistroComprobantes();
        ServicioVenta servicio = new ServicioVenta(registro);
        Producto producto = new Producto("P02", "Lápiz", 0.75);

        Venta venta = servicio.registrarVenta(List.of(producto), List.of(1));

        assertEquals(1, registro.cantidadRegistrada());
        assertEquals(0.75, venta.calcularSubtotal(), 0.001);
    }
}
