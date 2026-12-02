package co.cue.cafeteria.venta;

/** Total de unidades e ingresos vendidos para un producto. */
public record TotalPorProducto(String producto, long unidades, long total) {
}
